package iscteiul.ista.blackbattleship.suite129360.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object da US01: entrada como convidado na sala de Batalha Naval.
 * Os campos anotados são inicializados pela Page Factory de Selenide.open.
 */
public class GuestGamePage {
    @FindBy(xpath = "//button[normalize-space(.)='Consent']")
    private SelenideElement consent;
    @FindBy(xpath = "(//img[@alt='Battleship'])[1]")
    private SelenideElement battleship;
    @FindBy(css = "app-juicy-button:nth-of-type(2) .front > span")
    private SelenideElement playVsRobot;
    @FindBy(css = ".position-relative > .text-center")
    private SelenideElement nickname;
    @FindBy(xpath = "//button[@type='submit' and normalize-space(.)='Continue']")
    private SelenideElement continueButton;
    @FindBy(css = ".text-end > .text-truncate")
    private SelenideElement playerName;

    /**
     * Abre a página inicial e inicializa os campos com Page Factory.
     * @return página pronta para executar o cenário gravado
     */
    @Step("Abrir papergames como visitante")
    public static GuestGamePage open() {
        return Selenide.open("https://papergames.io/en", GuestGamePage.class);
    }

    /** Fecha o aviso opcional de cookies antes de escolher o jogo. */
    @Step("Tratar o aviso de cookies")
    public void acceptCookiesIfPresent() {
        if (consent.is(visible, Duration.ofSeconds(5))) {
            consent.click();
            consent.shouldBe(hidden);
        }
    }

    /** Escolhe Batalha Naval e o modo contra o robot. */
    @Step("Escolher Batalha Naval e Play vs robot")
    public void chooseGameAndRobot() {
        battleship.click();
        playVsRobot.click();
    }

    /**
     * Identifica o convidado e continua para a sala.
     * @param name nickname a introduzir
     */
    @Step("Entrar como convidado com o nickname {name}")
    public void joinAsGuest(String name) {
        nickname.setValue(name);
        continueButton.click();
    }

    /**
     * Disponibiliza o elemento para a assertion na Page Test.
     * @return nome do jogador apresentado na sala
     */
    public SelenideElement playerName() {
        return playerName;
    }
}
