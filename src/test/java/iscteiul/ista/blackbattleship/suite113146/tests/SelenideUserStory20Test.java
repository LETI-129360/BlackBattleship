package iscteiul.ista.blackbattleship.suite113146.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.suite113146.pages.TournamentTimerPage;
import iscteiul.ista.blackbattleship.suite113146.support.SelenideSuiteTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

/** Versão Selenide da US20 da TestSuite_113146. */
@Epic("Lab 5 — Parte 2")
@Feature("TestSuite_113146 — Batalha Naval")
@Owner("113146")
@Tag("selenide-113146")
public class SelenideUserStory20Test extends SelenideSuiteTestBase {

    /** Verifica a opção 2 minutes e o resumo TIME / PLAYER. */
    @Test
    @Story("US20 — Definir o tempo por jogador")
    @DisplayName("US20 — Definir dois minutos por jogador (Selenide)")
    public void userStory20() {
        TournamentTimerPage page = TournamentTimerPage.open();
        page.acceptCookiesIfPresent();
        page.revealCustomization();
        page.selectTwoMinutesPerPlayer();

        page.selectedTwoMinutes().shouldBe(visible).shouldHave(exactText("2 minutes"));
        page.timePerPlayerSummary().shouldBe(visible).shouldHave(text("2 minutes"));
    }
}
