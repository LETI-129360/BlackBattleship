package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for US05 - Consultar as regras.
 */
public class UserStory5 {
    private static final String PAGE_URL = "https://papergames.io/en/battleship";
    private static final By RULES_HEADING = By.xpath(
            "//*[normalize-space(.)='Rules of Battleship game online']");
    private static final By BOARD_RULE = By.xpath(
            "//p[contains(normalize-space(.), '10x10 grid')]");
    private static final By FLEET_RULE = By.xpath(
            "//p[contains(normalize-space(.), 'a fleet of five ships')]");
    private static final By VICTORY_RULE = By.xpath(
            "//p[contains(normalize-space(.), 'sinks the whole of their opponent') "
                    + "and contains(normalize-space(.), 'fleet wins the game')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Creates the page object.
     *
     * @param driver browser controlled by Selenium
     */
    public UserStory5(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the Battleship page and waits for the rules section.
     */
    public void open() {
        driver.get(PAGE_URL);
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(RULES_HEADING));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", heading);
    }

    /**
     * Reports whether the rules heading is visible.
     *
     * @return true when the heading is visible
     */
    public boolean rulesHeadingIsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(RULES_HEADING)).isDisplayed();
    }

    /**
     * Reports whether the rules mention a 10x10 grid.
     *
     * @return true when the board rule is present
     */
    public boolean rulesMentionTenByTenGrid() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(BOARD_RULE)).isDisplayed();
    }

    /**
     * Reports whether the rules mention five ships.
     *
     * @return true when the fleet rule is present
     */
    public boolean rulesMentionFiveShips() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(FLEET_RULE)).isDisplayed();
    }

    /**
     * Reports whether the rules explain the victory condition.
     *
     * @return true when the victory rule is present
     */
    public boolean rulesExplainVictoryCondition() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(VICTORY_RULE)).isDisplayed();
    }
}
