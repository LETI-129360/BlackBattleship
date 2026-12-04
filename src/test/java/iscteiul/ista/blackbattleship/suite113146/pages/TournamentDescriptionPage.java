package iscteiul.ista.blackbattleship.suite113146.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/** Page Object e Page Factory da US18: descrever um torneio. */
public class TournamentDescriptionPage {
    /** Descrição usada pelo cenário gravado na Parte 1. */
    public static final String DESCRIPTION = "Torneio do grupo 7";

    @FindBy(xpath = "//button[normalize-space(.)='Consent']")
    private SelenideElement consent;
    @FindBy(css = ".tf__field:nth-child(3) > .btn")
    private SelenideElement addDescription;
    @FindBy(id = "tf-desc")
    private SelenideElement description;
    @FindBy(xpath = "//*[not(self::textarea) and not(.//textarea) "
            + "and normalize-space(.)='Torneio do grupo 7']")
    private SelenideElement previewDescription;
    @FindBy(xpath = "//*[translate(normalize-space(.), ' ', '')='18/1000']")
    private SelenideElement characterCounter;

    /**
     * Abre a configuração de um torneio e inicializa a Page Factory.
     *
     * @return formulário de criação do torneio
     */
    @Step("Abrir a configuração de um torneio de Batalha Naval")
    public static TournamentDescriptionPage open() {
        return Selenide.open(
                "https://papergames.io/en/t/create-tournament?game=Battleships",
                TournamentDescriptionPage.class);
    }

    /** Fecha o aviso opcional de cookies. */
    @Step("Tratar o aviso de cookies")
    public void acceptCookiesIfPresent() {
        if (consent.is(visible, Duration.ofSeconds(5))) {
            consent.click();
            consent.shouldBe(hidden);
        }
    }

    /** Revela o campo opcional de descrição. */
    @Step("Revelar o campo de descrição")
    public void revealDescription() {
        addDescription.click();
        description.shouldBe(visible);
    }

    /**
     * Introduz a descrição do torneio.
     *
     * @param tournamentDescription descrição a introduzir
     */
    @Step("Preencher a descrição: {tournamentDescription}")
    public void enterDescription(String tournamentDescription) {
        description.setValue(tournamentDescription);
    }

    /** @return campo de descrição */
    public SelenideElement description() {
        return description;
    }

    /** @return descrição apresentada na pré-visualização */
    public SelenideElement previewDescription() {
        return previewDescription;
    }

    /** @return contador de caracteres da descrição */
    public SelenideElement characterCounter() {
        return characterCounter;
    }
}
