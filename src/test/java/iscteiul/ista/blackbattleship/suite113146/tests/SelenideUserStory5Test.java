package iscteiul.ista.blackbattleship.suite113146.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.suite113146.pages.BattleshipRulesPage;
import iscteiul.ista.blackbattleship.suite113146.support.SelenideSuiteTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;

/** Versão Selenide da US05 da TestSuite_113146. */
@Epic("Lab 5 — Parte 2")
@Feature("TestSuite_113146 — Batalha Naval")
@Owner("113146")
@Tag("selenide-113146")
public class SelenideUserStory5Test extends SelenideSuiteTestBase {

    /** Verifica o tabuleiro, a frota e a condição de vitória publicados. */
    @Test
    @Story("US05 — Consultar as regras")
    @DisplayName("US05 — Consultar as regras (Selenide)")
    public void userStory5() {
        BattleshipRulesPage page = BattleshipRulesPage.open();
        page.acceptCookiesIfPresent();

        page.rulesHeading().shouldBe(visible);
        page.boardRule().shouldBe(visible);
        page.fleetRule().shouldBe(visible);
        page.victoryRule().shouldBe(visible);
    }
}
