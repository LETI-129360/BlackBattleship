package iscteiul.ista.blackbattleship.suite113146.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/** Page Object e Page Factory da US05: consultar as regras de Batalha Naval. */
public class BattleshipRulesPage {
    @FindBy(xpath = "//button[normalize-space(.)='Consent']")
    private SelenideElement consent;
    @FindBy(xpath = "//*[normalize-space(.)='Rules of Battleship game online']")
    private SelenideElement rulesHeading;
    @FindBy(xpath = "//p[contains(normalize-space(.), '10x10 grid')]")
    private SelenideElement boardRule;
    @FindBy(xpath = "//p[contains(normalize-space(.), 'a fleet of five ships')]")
    private SelenideElement fleetRule;
    @FindBy(xpath = "//p[contains(normalize-space(.), "
            + "'sinks the whole of their opponent') and "
            + "contains(normalize-space(.), 'fleet wins the game')]")
    private SelenideElement victoryRule;

    /**
     * Abre a página de Batalha Naval e inicializa os campos da Page Factory.
     *
     * @return página com a secção de regras
     */
    @Step("Abrir a página de Batalha Naval")
    public static BattleshipRulesPage open() {
        return Selenide.open("https://papergames.io/en/battleship",
                BattleshipRulesPage.class);
    }

    /** Fecha o aviso opcional de cookies. */
    @Step("Tratar o aviso de cookies")
    public void acceptCookiesIfPresent() {
        if (consent.is(visible, Duration.ofSeconds(5))) {
            consent.click();
            consent.shouldBe(hidden);
        }
    }

    /** @return título da secção de regras */
    public SelenideElement rulesHeading() {
        return rulesHeading;
    }

    /** @return regra que descreve o tabuleiro 10 x 10 */
    public SelenideElement boardRule() {
        return boardRule;
    }

    /** @return regra que descreve a frota de cinco navios */
    public SelenideElement fleetRule() {
        return fleetRule;
    }

    /** @return regra que descreve a condição de vitória */
    public SelenideElement victoryRule() {
        return victoryRule;
    }
}
