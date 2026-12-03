package iscteiul.ista.blackbattleship.suite113146.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/** Page Object e Page Factory da US19: escolher o formato das partidas. */
public class TournamentFormatPage {
    @FindBy(xpath = "//button[normalize-space(.)='Consent']")
    private SelenideElement consent;
    @FindBy(xpath = "//*[self::button or self::a or @role='button']"
            + "[contains(normalize-space(.), 'Customize')]")
    private SelenideElement customize;
    @FindBy(xpath = "//app-choice-group[@formcontrolname='maxGamesPerRound']"
            + "//label[.//span[normalize-space(.)='Best of 5']]")
    private SelenideElement bestOfFive;
    @FindBy(xpath = "//app-choice-group[@formcontrolname='maxGamesPerRound']"
            + "//label[contains(concat(' ', normalize-space(@class), ' '), "
            + "' choice--selected ')][.//span[normalize-space(.)='Best of 5']]")
    private SelenideElement selectedBestOfFive;
    @FindBy(xpath = "//*[normalize-space(.)='Format' or normalize-space(.)='FORMAT']"
            + "/parent::*[.//*[normalize-space(.)='Best of 5']]")
    private SelenideElement formatSummary;

    /**
     * Abre a configuração de um torneio e inicializa a Page Factory.
     *
     * @return formulário com as opções de formato
     */
    @Step("Abrir a configuração de um torneio de Batalha Naval")
    public static TournamentFormatPage open() {
        return Selenide.open(
                "https://papergames.io/en/t/create-tournament?game=Battleships",
                TournamentFormatPage.class);
    }

    /** Fecha o aviso opcional de cookies. */
    @Step("Tratar o aviso de cookies")
    public void acceptCookiesIfPresent() {
        if (consent.is(visible, Duration.ofSeconds(5))) {
            consent.click();
            consent.shouldBe(hidden);
        }
    }

    /** Abre as opções de configuração da partida. */
    @Step("Abrir Customize")
    public void revealCustomization() {
        customize.click();
        bestOfFive.shouldBe(visible);
    }

    /** Seleciona o formato Best of 5. */
    @Step("Selecionar Best of 5")
    public void selectBestOfFive() {
        bestOfFive.click();
    }

    /** @return opção Best of 5 selecionada */
    public SelenideElement selectedBestOfFive() {
        return selectedBestOfFive;
    }

    /** @return resumo FORMAT */
    public SelenideElement formatSummary() {
        return formatSummary;
    }
}
