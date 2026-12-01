package iscteiul.ista.blackbattleship.suite129360.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/** Page Object e Page Factory da US17: abrir a explicação da classificação RANKA. */
public class RankaPage {
    @FindBy(xpath = "//button[normalize-space(.)='Consent']")
    private SelenideElement consent;
    @FindBy(css = ".area-ranka a")
    private SelenideElement learnMore;
    @FindBy(xpath = "//h1[normalize-space(.)='RANKA']")
    private SelenideElement title;

    /**
     * Abre o jogo e inicializa os campos da Page Factory.
     * @return página que permite navegar para a explicação RANKA
     */
    @Step("Abrir Batalha Naval e o painel RANKA")
    public static RankaPage open() {
        return Selenide.open("https://papergames.io/en/battleship", RankaPage.class);
    }

    /** Fecha o aviso opcional de cookies. */
    @Step("Tratar o aviso de cookies")
    public void acceptCookiesIfPresent() {
        if (consent.is(visible, Duration.ofSeconds(5))) {
            consent.click();
            consent.shouldBe(hidden);
        }
    }

    /** Abre Learn more e acompanha uma eventual nova janela declarada na ligação. */
    @Step("Abrir Learn more de RANKA")
    public void openLearnMore() {
        boolean opensNewWindow = "_blank".equals(learnMore.getAttribute("target"));
        learnMore.click();
        if (opensNewWindow) {
            Selenide.switchTo().window(1);
        }
    }

    /**
     * Fornece o título da explicação para a verificação do cenário gravado.
     * @return elemento do título RANKA
     */
    public SelenideElement explanationTitle() {
        return title;
    }
}
