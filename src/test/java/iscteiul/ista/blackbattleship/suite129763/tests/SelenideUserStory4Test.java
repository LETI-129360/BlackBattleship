package iscteiul.ista.blackbattleship.suite129763.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.suite129763.pages.HomePage;
import iscteiul.ista.blackbattleship.suite129763.pages.MatchmakingPage;
import iscteiul.ista.blackbattleship.suite129763.pages.NicknamePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Page Test Class da UserStory4 (Selenide): encontrar um adversário online.
 * Usa as páginas {@link HomePage}, {@link NicknamePage} e {@link MatchmakingPage}.
 * A indisponibilidade de adversários não é tratada como defeito do jogo: nesse caso o teste é ignorado.
 */
class SelenideUserStory4Test {

    private static final String NICKNAME = "Lab5Jogador129763";

    private HomePage homePage;
    private NicknamePage nicknamePage;
    private MatchmakingPage matchmakingPage;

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
        matchmakingPage = page(MatchmakingPage.class);
    }

    /** Fecha o browser no final de cada teste. */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    /** No modo online, havendo outro jogador disponível, a partida é estabelecida e o adversário é identificado. */
    @Test
    void procurarAdversarioOnline() {
        homePage.openHomePage();
        homePage.rejectConsentIfPresent();
        homePage.clickBattleshipGame();
        homePage.clickPlayOnline();

        nicknamePage.typeNickname(NICKNAME);
        nicknamePage.clickContinue();

        assertTrue(nicknamePage.isNicknameDialogClosed(), "O diálogo de nickname devia fechar após confirmar.");

        assumeTrue(matchmakingPage.isMatchEstablished(),
                "Sem adversários disponíveis: não é um defeito do jogo, teste ignorado.");

        List<String> players = matchmakingPage.getPlayerNames();
        assertTrue(players.contains(NICKNAME), "A sala devia mostrar o meu nickname: " + players);
        assertTrue(players.stream().anyMatch(name -> !name.equals(NICKNAME)),
                "A sala devia mostrar outro jogador como adversário: " + players);
    }
}