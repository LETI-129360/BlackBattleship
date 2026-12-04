package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da UserStory4 (papergames.io - Battleship).
 * Cenário: convidar um amigo online para Battleship e definir o nome de jogador.
 * Contém apenas localizadores e operações sobre a página; as asserções ficam na classe de testes.
 */
public class UserStory4 {

    /** URL da página inicial. */
    public static final String URL = "https://papergames.io/en/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ---------- Localizadores ----------
    private final By battleshipGame = By.xpath("(//img[@alt='Battleship'])[1]");
    private final By playWithFriendButton = By.cssSelector("app-juicy-button:nth-of-type(1) .front");
    private final By playVsRobotButton = By.cssSelector("app-juicy-button:nth-of-type(2) .front");
    private final By consentButton = By.xpath("//button[.//p[normalize-space()='Consent']]");
    private final By doNotConsentButton = By.xpath("//button[.//p[normalize-space()='Do not consent']]");
    private final By nicknameInput = By.cssSelector(".position-relative > .text-center");
    private final By continueButton = By.xpath("//button[@type='submit' and normalize-space()='Continue']");
    private final By dialogFooter = By.cssSelector(".flex-column > .justify-content-end");

    /**
     * Cria o Page Object.
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página inicial do papergames.io. */
    public void openHomePage() {
        driver.get(URL);
    }

    /** Cliquei no jogo Battleship. */
    public void clickBattleshipGame() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipGame)).click();
    }

    /**
     * Pausa curta para a execução se assemelhar à utilização por um humano.
     * @param millis duração em milissegundos
     */
    public void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Escreve o nome de jogador (nickname).
     * @param nickname nome de jogador a escrever
     */
    public void typeNickname(String nickname) {
        var input = wait.until(ExpectedConditions.elementToBeClickable(nicknameInput));
        input.click();
        input.clear();
        input.sendKeys(nickname);
    }

    /** Cliquei na confirmação do meu nome de jogador (botão Continue). */
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /** @return true se o campo de nickname está visível (diálogo aberto) */
    public boolean isNicknameInputDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** @return true se o diálogo de nickname fechou após a confirmação */
    public boolean isNicknameDialogClosed() {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(nicknameInput));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Carreguei na tecla "Convidar um amigo online" (Play with a friend). */
    public void clickPlayWithFriend() {
        wait.until(ExpectedConditions.elementToBeClickable(playWithFriendButton)).click();
    }


    /** Aceitei as restrições do jogo (botão Consent), caso o diálogo apareça. */
    public void acceptConsentIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(consentButton)).click();
        } catch (TimeoutException ignored) {
            // diálogo de consentimento não apareceu
        }
    }

}