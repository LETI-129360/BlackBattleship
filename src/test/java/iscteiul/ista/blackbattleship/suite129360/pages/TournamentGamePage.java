package iscteiul.ista.blackbattleship.suite129360.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/** Page Object e Page Factory da US10: jogo selecionado na criação do torneio. */
public class TournamentGamePage {
    @FindBy(xpath = "//button[normalize-space(.)='Consent']")
    private SelenideElement consent;
    @FindBy(css = ".position-relative > .front")
    private SelenideElement createTournament;
    @FindBy(css = ".choice > span:nth-child(3)")
    private SelenideElement selectedGame;

    /**
     * Abre a página do jogo e inicializa a Page Factory.
     * @return página de Batalha Naval
     */
    @Step("Abrir a página de Batalha Naval")
    public static TournamentGamePage open() {
        return Selenide.open("https://papergames.io/en/battleship", TournamentGamePage.class);
    }

    /** Fecha o aviso de cookies quando está visível. */
    @Step("Tratar o aviso de cookies")
    public void acceptCookiesIfPresent() {
        if (consent.is(visible, Duration.ofSeconds(5))) {
            consent.click();
            consent.shouldBe(hidden);
        }
    }

    /** Abre a criação de torneios a partir do jogo selecionado. */
    @Step("Abrir a criação de torneios a partir de Batalha Naval")
    public void openTournamentCreation() {
        createTournament.click();
    }

    /**
     * Fornece o elemento da opção de jogo para a assertion do teste.
     * @return nome do jogo selecionado
     */
    public SelenideElement selectedGame() {
        return selectedGame;
    }
}
