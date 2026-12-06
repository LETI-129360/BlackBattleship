package iscteiul.ista.blackbattleship.suite129763.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.suite129763.pages.GamePage;
import iscteiul.ista.blackbattleship.suite129763.pages.HomePage;
import iscteiul.ista.blackbattleship.suite129763.pages.NicknamePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da UserStory2 (Selenide): jogar contra um robot.
 * Usa as páginas {@link HomePage}, {@link NicknamePage} e {@link GamePage}.
 */
class SelenideUserStory2Test {

    private static final String NICKNAME = "Lab5Jogador129763";

    /** Nome com que o papergames.io identifica o adversário computador. */
    private static final String ROBOT_NAME = "Paper Man";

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

    /** Cria as páginas através da Page Factory do Selenide. */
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

    /** Após escolher Play vs robot e identificar o convidado, a sala mostra o tabuleiro e o computador como adversário. */
    @Test
    void recusarConsentimentoEJogarContraRobo() {
        homePage.openHomePage();
        homePage.rejectConsentIfPresent();
        homePage.clickBattleshipGame();
        homePage.clickPlayVsRobot();

        nicknamePage.typeNickname(NICKNAME);
        nicknamePage.clickContinue();

        assertTrue(nicknamePage.isNicknameDialogClosed(), "O diálogo de nickname devia fechar após confirmar.");
        assertTrue(gamePage.isBoardDisplayed(), "A sala devia carregar o tabuleiro do computador.");
        assertEquals(ROBOT_NAME, gamePage.getOpponentName(),
                "O computador devia ser identificado como adversário.");
    }
}