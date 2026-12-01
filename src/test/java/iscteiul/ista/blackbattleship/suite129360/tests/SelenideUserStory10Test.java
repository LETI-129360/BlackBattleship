package iscteiul.ista.blackbattleship.suite129360.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite129360.pages.TournamentGamePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.OutputType;

import java.io.ByteArrayInputStream;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

/**
 * Versão Selenide de UserStoryTest10, da TestSuite_129360.
 * As operações e localizadores pertencem à Page Object; o teste mantém as
 * verificações do cenário Selenium original com espera automática nas assertions.
 */
@Epic("Lab 5 — Parte 2")
@Feature("TestSuite_129360 — Batalha Naval")
@Owner("129360")
@Tag("selenide-129360")
public class SelenideUserStory10Test {

    /** Configura Chrome e o registo de passos Selenide no relatório Allure. */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = Boolean.getBoolean("selenide.headless");
        Configuration.browserSize = "1440x1000";
        Configuration.pageLoadStrategy = "eager";
        Configuration.pageLoadTimeout = 60000;
        Configuration.timeout = 15000;
        Configuration.reportsFolder = "target/selenide/129360";
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true).savePageSource(true));
    }

    /** Guarda o ecrã final e fecha a sessão, mesmo quando o teste falha. */
    @AfterEach
    public void tearDown() {
        try {
            if (WebDriverRunner.hasWebDriverStarted()) {
                Allure.addAttachment("URL final", "text/plain", WebDriverRunner.url());
                byte[] screenshot = Selenide.screenshot(OutputType.BYTES);
                if (screenshot != null) {
                    Allure.addAttachment("Ecrã final", "image/png",
                            new ByteArrayInputStream(screenshot), ".png");
                }
            }
        } finally {
            Selenide.closeWebDriver();
            SelenideLogger.removeListener("allure");
        }
    }

    /** Reproduz a US10 com o resultado esperado na gravação da Parte 1. */
    @Test
    @Story("US10 — Selecionar Batalha Naval para um torneio")
    @DisplayName("US10 — Selecionar Batalha Naval para um torneio (Selenide)")
    public void userStory10() {
        TournamentGamePage page = TournamentGamePage.open();
        page.acceptCookiesIfPresent();
        page.openTournamentCreation();
        page.acceptCookiesIfPresent();
        page.selectedGame().shouldBe(visible).shouldHave(exactText("Battleship"));
    }
}
