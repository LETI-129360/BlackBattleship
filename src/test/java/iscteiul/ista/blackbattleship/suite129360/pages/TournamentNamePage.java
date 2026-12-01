package iscteiul.ista.blackbattleship.suite129360.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/** Page Object e Page Factory da US09: preencher o nome e ler a pré-visualização. */
public class TournamentNamePage {
    @FindBy(xpath = "//button[normalize-space(.)='Consent']")
    private SelenideElement consent;
    @FindBy(id = "tf-name")
    private SelenideElement name;
    @FindBy(css = "app-tournament-banner > div > div:nth-of-type(1) > div > div:nth-of-type(2)")
    private SelenideElement previewName;

    /**
     * Abre o formulário e inicializa os campos anotados, sem publicar torneios.
     * @return página do formulário de Batalha Naval
     */
    @Step("Abrir a configuração de um torneio de Batalha Naval")
    public static TournamentNamePage open() {
        return Selenide.open("https://papergames.io/en/t/create-tournament?game=Battleships",
                TournamentNamePage.class);
    }

    /** Fecha o aviso de cookies se for apresentado. */
    @Step("Tratar o aviso de cookies")
    public void acceptCookiesIfPresent() {
        if (consent.is(visible, Duration.ofSeconds(5))) {
            consent.click();
            consent.shouldBe(hidden);
        }
    }

    /**
     * Substitui o nome no formulário, emitindo os eventos normais de interação.
     * @param tournamentName nome do torneio
     */
    @Step("Preencher o nome do torneio: {tournamentName}")
    public void enterName(String tournamentName) {
        name.setValue(tournamentName);
    }

    /**
     * Disponibiliza a pré-visualização para verificação com espera automática.
     * @return elemento com o nome no resumo
     */
    public SelenideElement previewName() {
        return previewName;
    }
}
