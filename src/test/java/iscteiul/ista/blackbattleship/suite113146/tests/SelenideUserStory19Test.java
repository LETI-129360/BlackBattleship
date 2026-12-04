package iscteiul.ista.blackbattleship.suite113146.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.suite113146.pages.TournamentFormatPage;
import iscteiul.ista.blackbattleship.suite113146.support.SelenideSuiteTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

/** Versão Selenide da US19 da TestSuite_113146. */
@Epic("Lab 5 — Parte 2")
@Feature("TestSuite_113146 — Batalha Naval")
@Owner("113146")
@Tag("selenide-113146")
public class SelenideUserStory19Test extends SelenideSuiteTestBase {

    /** Verifica a opção Best of 5 e o resumo FORMAT. */
    @Test
    @Story("US19 — Escolher o formato das partidas")
    @DisplayName("US19 — Escolher Best of 5 (Selenide)")
    public void userStory19() {
        TournamentFormatPage page = TournamentFormatPage.open();
        page.acceptCookiesIfPresent();
        page.revealCustomization();
        page.selectBestOfFive();

        page.selectedBestOfFive().shouldBe(visible).shouldHave(exactText("Best of 5"));
        page.formatSummary().shouldBe(visible).shouldHave(text("Best of 5"));
    }
}
