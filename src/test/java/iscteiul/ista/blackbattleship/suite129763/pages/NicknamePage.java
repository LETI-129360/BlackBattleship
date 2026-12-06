package iscteiul.ista.blackbattleship.suite129763.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object Class (Selenide + Page Factory) do diálogo de escolha de nickname.
 * Contém apenas localizadores e operações sobre a página; as asserções ficam nas classes de teste.
 */
public class NicknamePage {

    @FindBy(css = ".position-relative > .text-center")
    private SelenideElement nicknameInput;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Continue']")
    private SelenideElement continueButton;

    /**
     * Escreve o nome de jogador (nickname).
     * @param nickname nome de jogador a escrever
     */
    public void typeNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /** Clica na confirmação do nome de jogador (botão Continue). */
    public void clickContinue() {
        continueButton.shouldBe(enabled).click();
    }

    /** @return true se o campo de nickname está visível (diálogo aberto) */
    public boolean isNicknameInputDisplayed() {
        try {
            nicknameInput.shouldBe(visible);
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }

    /** @return true se o botão Continue está desativado */
    public boolean isContinueDisabled() {
        try {
            continueButton.shouldBe(disabled, Duration.ofSeconds(3));
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }

    /** @return true se o botão Continue está ativo */
    public boolean isContinueEnabled() {
        try {
            continueButton.shouldBe(enabled, Duration.ofSeconds(3));
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }

    /** @return true se o diálogo de nickname fechou após a confirmação */
    public boolean isNicknameDialogClosed() {
        try {
            nicknameInput.shouldBe(hidden);
            return true;
        } catch (UIAssertionError e) {
            return false;
        }
    }
}
