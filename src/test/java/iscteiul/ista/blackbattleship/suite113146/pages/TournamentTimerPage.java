package iscteiul.ista.blackbattleship.suite113146.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/** Page Object e Page Factory da US20: definir o tempo por jogador. */
public class TournamentTimerPage {
    @FindBy(xpath = "//button[normalize-space(.)='Consent']")
    private SelenideElement consent;
    @FindBy(xpath = "//*[self::button or self::a or @role='button']"
            + "[contains(normalize-space(.), 'Customize')]")
    private SelenideElement customize;
    @FindBy(xpath = "//app-choice-group[.//span[normalize-space(.)='2 minutes']]"
            + "//label[.//span[normalize-space(.)='2 minutes']]")
    private SelenideElement twoMinutes;
    @FindBy(xpath = "//app-choice-group[.//span[normalize-space(.)='2 minutes']]"
            + "//label[contains(concat(' ', normalize-space(@class), ' '), "
            + "' choice--selected ')][.//span[normalize-space(.)='2 minutes']]")
    private SelenideElement selectedTwoMinutes;
    @FindBy(xpath = "//*[normalize-space(.)='Time / player' "
            + "or normalize-space(.)='TIME / PLAYER']"
            + "/parent::*[.//*[normalize-space(.)='2 minutes']]")
    private SelenideElement timePerPlayerSummary;

    /**
     * Abre a configuração de um torneio e inicializa a Page Factory.
     *
     * @return formulário com as opções de tempo
     */
    @Step("Abrir a configuração de um torneio de Batalha Naval")
    public static TournamentTimerPage open() {
        return Selenide.open(
                "https://papergames.io/en/t/create-tournament?game=Battleships",
                TournamentTimerPage.class);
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
        twoMinutes.shouldBe(visible);
    }

    /** Seleciona dois minutos por jogador. */
    @Step("Selecionar 2 minutes")
    public void selectTwoMinutesPerPlayer() {
        twoMinutes.click();
    }

    /** @return opção de dois minutos selecionada */
    public SelenideElement selectedTwoMinutes() {
        return selectedTwoMinutes;
    }

    /** @return resumo TIME / PLAYER */
    public SelenideElement timePerPlayerSummary() {
        return timePerPlayerSummary;
    }
}
