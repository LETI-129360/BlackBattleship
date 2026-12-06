package iscteiul.ista.blackbattleship.suite129763.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object Class (Selenide + Page Factory) da partida online estabelecida após a procura de adversário.
 * Contém apenas localizadores e operações sobre a página; as asserções ficam nas classes de teste.
 */
public class MatchmakingPage {

    /** Título do tabuleiro do jogador, visível quando a partida arranca. */
    @FindBy(xpath = "//*[normalize-space(text())='Your boats']")
    private SelenideElement yourBoatsLabel;

    /** Botão para abortar a partida, visível numa partida em curso. */
    @FindBy(xpath = "//button[normalize-space()='Abort game']")
    private SelenideElement abortGameButton;

    /** Nomes dos jogadores na barra da sala (o do jogador e o do adversário, sem depender do lado). */
    @FindBy(css = "app-room-players .col-6 .flex-column > span")
    private ElementsCollection playerNames;

    /** @return true se a partida foi estabelecida (tabuleiro do jogador e botão de abortar visíveis) */
    public boolean isMatchEstablished() {
        try {
            yourBoatsLabel.shouldBe(visible, Duration.ofSeconds(40));
            abortGameButton.shouldBe(visible, Duration.ofSeconds(5));
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }

    /** @return os nomes dos jogadores apresentados na sala (sem textos vazios nem tempos do relógio) */
    public List<String> getPlayerNames() {
        playerNames.shouldHave(sizeGreaterThanOrEqual(2), Duration.ofSeconds(10));
        return playerNames.texts().stream()
                .map(String::trim)
                .filter(text -> !text.isBlank())
                .filter(text -> !text.matches("\\d+:\\d+"))
                .toList();
    }
}