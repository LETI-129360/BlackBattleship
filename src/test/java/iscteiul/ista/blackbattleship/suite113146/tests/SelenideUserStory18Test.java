package iscteiul.ista.blackbattleship.suite113146.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.suite113146.pages.TournamentDescriptionPage;
import iscteiul.ista.blackbattleship.suite113146.support.SelenideSuiteTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

/** Versão Selenide da US18 da TestSuite_113146. */
@Epic("Lab 5 — Parte 2")
@Feature("TestSuite_113146 — Batalha Naval")
@Owner("113146")
@Tag("selenide-113146")
public class SelenideUserStory18Test extends SelenideSuiteTestBase {

    /** Verifica o campo, a pré-visualização e o contador da descrição. */
    @Test
    @Story("US18 — Descrever um torneio")
    @DisplayName("US18 — Descrever um torneio (Selenide)")
    public void userStory18() {
        TournamentDescriptionPage page = TournamentDescriptionPage.open();
        page.acceptCookiesIfPresent();
        page.revealDescription();
        page.enterDescription(TournamentDescriptionPage.DESCRIPTION);

        page.description().shouldHave(value(TournamentDescriptionPage.DESCRIPTION));
        page.previewDescription().shouldBe(visible);
        page.characterCounter().shouldHave(matchText("18\\s*/\\s*1000"));
    }
}
