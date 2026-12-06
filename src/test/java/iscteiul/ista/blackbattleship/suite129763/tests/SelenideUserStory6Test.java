package iscteiul.ista.blackbattleship.suite129763.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.suite129763.pages.GamePage;
import iscteiul.ista.blackbattleship.suite129763.pages.GamePage.ShotResult;
import iscteiul.ista.blackbattleship.suite129763.pages.HomePage;
import iscteiul.ista.blackbattleship.suite129763.pages.NicknamePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static com.codeborne.selenide.Selenide.open;

/**
 * Page Test Class da UserStory6 (Selenide): disparar por turnos contra o robot.
 * Usa as páginas {@link HomePage}, {@link NicknamePage} e {@link GamePage}.
 */
class SelenideUserStory6Test {

    private static final String NICKNAME = "Lab5Jogador129763";

    /** Limite de tiros, para o teste nunca ficar em ciclo infinito. */
    private static final int MAX_SHOTS = 60;

    private HomePage homePage;
    private NicknamePage nicknamePage;
    private GamePage gamePage;

    /** Configura o Selenide (Chrome, tamanho da janela e tempo máximo de espera). */
    @BeforeAll
    static void configure() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10_000;
    }

    /** Abre o browser e cria as páginas através da Page Factory do Selenide. */
    @BeforeEach
    void setUp() {
        open("about:blank");
        homePage = page(HomePage.class);
        nicknamePage = page(NicknamePage.class);
        gamePage = page(GamePage.class);
    }

    /** Fecha o browser no final de cada teste. */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    /**
     * Numa partida contra o robot, um acerto permite repetir e um tiro na água transfere a vez.
     * As casas a disparar dependem do que o tabuleiro mostra, sem assumir posições fixas dos navios.
     */
    @Test
    void dispararPorTurnos() {
        homePage.openHomePage();
        homePage.rejectConsentIfPresent();
        homePage.clickBattleshipGame();
        homePage.clickPlayVsRobot();

        nicknamePage.typeNickname(NICKNAME);
        nicknamePage.clickContinue();
        assertTrue(gamePage.isBoardDisplayed(), "A sala devia carregar o tabuleiro.");

        boolean seenHit = false;
        boolean seenMiss = false;

        for (int shot = 1; shot <= MAX_SHOTS && !(seenHit && seenMiss); shot++) {
            if (!gamePage.waitForMyTurn()) {
                assertTrue(gamePage.isGameOver(), "Devia ser a minha vez antes do tiro " + shot + ".");
                break;
            }

            ShotResult result = gamePage.shootAtFirstUntouchedCell();
            if (result == ShotResult.GAME_OVER) {
                break;
            }

            if (result == ShotResult.HIT) {
                seenHit = true;
                assertTrue(gamePage.isMyTurnKept(), "Após um acerto, devia manter a vez (tiro " + shot + ").");
            } else {
                seenMiss = true;
                assertTrue(gamePage.hasTurnPassed(), "Após um tiro na água, a vez devia passar (tiro " + shot + ").");
            }
        }

        assertTrue(seenHit || seenMiss, "Devia ter sido possível efetuar pelo menos um tiro.");
    }
}