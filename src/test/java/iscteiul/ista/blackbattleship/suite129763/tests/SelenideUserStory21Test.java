package iscteiul.ista.blackbattleship.suite129763.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.suite129763.pages.HomePage;
import iscteiul.ista.blackbattleship.suite129763.pages.NicknamePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da UserStory21 (Selenide): escolher um nickname.
 * Usa as páginas {@link HomePage} e {@link NicknamePage}.
 */
class SelenideUserStory21Test {

    private HomePage homePage;
    private NicknamePage nicknamePage;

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
        homePage = page(HomePage.class);
        nicknamePage = page(NicknamePage.class);
    }

    /** Fecha o browser no final de cada teste. */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    /** Com o campo vazio o Continue está desativado; com nickname fica ativo e o diálogo fecha ao confirmar. */
    @Test
    void validarNicknameAntesDeJogarContraRobo() {
        homePage.openHomePage();
        homePage.acceptConsentIfPresent();
        homePage.clickBattleshipGame();
        homePage.clickPlayVsRobot();

        assertTrue(nicknamePage.isNicknameInputDisplayed(), "O pedido de nickname devia aparecer.");
        assertTrue(nicknamePage.isContinueDisabled(), "Com o campo vazio, o Continue devia estar desativado.");

        nicknamePage.typeNickname("Jogador129763");

        assertTrue(nicknamePage.isContinueEnabled(), "Com nickname, o Continue devia ficar ativo.");
        nicknamePage.clickContinue();
        assertTrue(nicknamePage.isNicknameDialogClosed(), "O diálogo de nickname devia fechar após confirmar.");
    }
}