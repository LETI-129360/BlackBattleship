package iscteiul.ista.blackbattleship.suite129763.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementNotFound;
import com.codeborne.selenide.ex.UIAssertionError;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class (Selenide + Page Factory) da sala de jogo do Battleship.
 * Contém apenas localizadores e operações sobre a página; as asserções ficam nas classes de teste.
 */
public class GamePage {

    /** Resultado visível de um tiro no tabuleiro do adversário. */
    public enum ShotResult {
        /** O tiro acertou num navio. */
        HIT,
        /** O tiro caiu na água. */
        MISS,
        /** A partida terminou e o tabuleiro deixou de estar disponível. */
        GAME_OVER
    }

    private static final Pattern CELL_ID = Pattern.compile("cell-\\d+-\\d+");

    /** Número máximo de cliques na mesma casa, caso o jogo ainda não esteja pronto a aceitar o tiro. */
    private static final int MAX_CLICK_ATTEMPTS = 5;

    /** Tempo máximo, em segundos, que o adversário computador tem para responder a um tiro na água. */
    private static final int OPPONENT_REPLY_TIMEOUT_SECONDS = 60;

    /** Tempo máximo para a faixa de ataque voltar a ficar visível. */
    private static final int MY_TURN_TIMEOUT_SECONDS = 60;

    /**
     * Devolve o HTML do tabuleiro do próprio jogador (a tabela "table-board" que não é a do adversário).
     * A tabela é procurada de cada vez, porque a página pode substituí-la por outra.
     */
    private static final String MY_BOARD_HTML =
            "var t = Array.from(document.querySelectorAll('table.table-board'))"
                    + ".filter(function (x) { return !/^board_ai/.test(x.id); })[0];"
                    + "return t ? t.outerHTML : null;";

    /** Estado do tabuleiro do jogador imediatamente antes do último tiro. */
    private String myBoardBeforeShot;

    /** Tabuleiro do adversário computador (o id tem um sufixo aleatório, por isso usa-se só o prefixo). */
    @FindBy(css = "[id^='board_ai']")
    private SelenideElement board;

    /** Nome do adversário, apresentado na barra de jogadores da sala. */
    @FindBy(css = "app-room-players .flex-row-reverse .flex-column > span")
    private SelenideElement opponentName;

    /** Casas do tabuleiro do adversário ainda por disparar (têm a mira e não têm a marca de água). */
    @FindBy(css = "[id^='board_ai'] td.null svg:not(.no-hit)")
    private ElementsCollection untouchedCells;

    /** Faixa «Attack your opponent!» do tabuleiro do adversário. */
    @FindBy(css = "div.header.attack")
    private SelenideElement myTurnHeader;

    /** Recompensa apresentada quando a partida termina. */
    @FindBy(css = "app-game-stats .reward-coin")
    private SelenideElement gameOverReward;

    /** @return true se o tabuleiro foi carregado e está visível */
    public boolean isBoardDisplayed() {
        try {
            board.shouldBe(visible, Duration.ofSeconds(15));
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }

    /** @return o nome do adversário apresentado na sala */
    public String getOpponentName() {
        return opponentName.shouldBe(visible, Duration.ofSeconds(15)).getText().trim();
    }

    /** @return true se, dentro do tempo de espera, a faixa de ataque está visível */
    public boolean waitForMyTurn() {
        long deadline = System.currentTimeMillis() + MY_TURN_TIMEOUT_SECONDS * 1000L;
        while (System.currentTimeMillis() < deadline) {
            if (isGameOver()) {
                return false;
            }
            if (myTurnHeader.is(visible)) {
                return true;
            }
            sleep(250);
        }
        return false;
    }

    /** @return true se a página mostra o ecrã de resultado da partida */
    public boolean isGameOver() {
        return gameOverReward.exists();
    }

    /**
     * Dispara na primeira casa que o tabuleiro mostra como ainda por disparar e lê o resultado visível.
     * Não assume posições de navios: a casa escolhida depende apenas do estado atual do tabuleiro.
     * Antes do tiro, guarda o estado do tabuleiro do jogador para depois detetar se o adversário jogou.
     * @return {@link ShotResult#HIT} se a casa passou a mostrar um acerto, {@link ShotResult#MISS} se mostrar água
     */
    public ShotResult shootAtFirstUntouchedCell() {
        try {
            SelenideElement first = untouchedCells.first().shouldBe(visible);
            String cellClass = first.closest("td").getAttribute("class");
            Matcher matcher = CELL_ID.matcher(cellClass == null ? "" : cellClass);
            if (!matcher.find()) {
                throw new IllegalStateException("Não foi possível identificar a casa a disparar.");
            }
            SelenideElement shotCell = board.$("td." + matcher.group());
            SelenideElement result = shotCell.$("div.hit, svg.no-hit");

            myBoardBeforeShot = myBoardHtml();

            for (int attempt = 1; attempt <= MAX_CLICK_ATTEMPTS; attempt++) {
                if (!result.exists()) {
                    shotCell.$("svg:not(.no-hit)").click();
                }
                try {
                    result.shouldBe(exist, Duration.ofSeconds(3));
                    break;
                } catch (UIAssertionError e) {
                    if (attempt == MAX_CLICK_ATTEMPTS) {
                        throw e;
                    }
                }
            }
            return shotCell.$("div.hit").exists() ? ShotResult.HIT : ShotResult.MISS;
        } catch (ElementNotFound e) {
            if (isGameOver()) {
                return ShotResult.GAME_OVER;
            }
            throw e;
        }
    }

    /**
     * Verifica que o jogador continua a atacar (o que se espera após um acerto): durante alguns segundos,
     * o adversário não joga, ou seja, o tabuleiro do jogador não muda.
     * @return true se o tabuleiro do jogador se manteve igual
     */
    public boolean isMyTurnKept() {
        sleep(3000);
        String now = myBoardHtml();
        boolean kept = now != null && now.equals(myBoardBeforeShot);
        return kept;
    }

    /**
     * Verifica que a vez passou para o adversário (o que se espera após um tiro na água): dentro do tempo
     * de espera, a jogada do adversário aparece no tabuleiro do jogador, que deixa de estar igual ao anterior.
     * @return true se o tabuleiro do jogador foi alterado pela jogada do adversário
     */
    public boolean hasTurnPassed() {
        long deadline = System.currentTimeMillis() + OPPONENT_REPLY_TIMEOUT_SECONDS * 1000L;
        String now = null;
        while (System.currentTimeMillis() < deadline) {
            now = myBoardHtml();
            if (now != null && !now.equals(myBoardBeforeShot)) {
                return true;
            }
            if (now == null && gameOverReward.exists()) {
                return true;
            }
            sleep(250);
        }
        return false;
    }

    private String myBoardHtml() {
        return executeJavaScript(MY_BOARD_HTML);
    }
}