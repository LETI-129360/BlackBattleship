package iscteiul.ista.blackbattleship.suite129763.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class (Selenide + Page Factory) da página inicial do papergames.io e do jogo Battleship.
 * Contém apenas localizadores e operações sobre a página; as asserções ficam nas classes de teste.
 */
public class HomePage {

    /** URL da página inicial. */
    public static final String URL = "https://papergames.io/en/";

    @FindBy(xpath = "(//img[@alt='Battleship'])[1]")
    private SelenideElement battleshipGame;

    @FindBy(css = "app-juicy-button:nth-of-type(2) .front")
    private SelenideElement playVsRobotButton;

    /** Botão «Play online» (confirmar no Inspect Element se o texto for diferente). */
    @FindBy(xpath = "//*[normalize-space(text())='Play online']")
    private SelenideElement playOnlineButton;

    @FindBy(xpath = "//button[.//p[normalize-space()='Consent']]")
    private SelenideElement consentButton;

    @FindBy(xpath = "//button[.//p[normalize-space()='Do not consent']]")
    private SelenideElement doNotConsentButton;

    /** Abre a página inicial do papergames.io. */
    public void openHomePage() {
        open(URL);
    }

    /** Aceita o consentimento (botão Consent), apenas se o diálogo aparecer. */
    public void acceptConsentIfPresent() {
        try {
            consentButton.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError ignored) {
            // o diálogo de consentimento não apareceu
        }
    }

    /** Recusa o consentimento (botão "Do not consent"), apenas se o diálogo aparecer. */
    public void rejectConsentIfPresent() {
        try {
            doNotConsentButton.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError ignored) {
            // o diálogo de consentimento não apareceu
        }
    }

    /** Clica no jogo Battleship. */
    public void clickBattleshipGame() {
        battleshipGame.shouldBe(visible).click();
    }

    /** Clica para jogar contra o robô (Play vs robot). */
    public void clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
    }

    /** Clica para jogar online contra outro jogador (Play online). */
    public void clickPlayOnline() {
        playOnlineButton.shouldBe(visible).click();
    }
}