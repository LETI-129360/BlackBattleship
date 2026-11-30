package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for US19 - Escolher o formato das partidas.
 */
public class UserStory19 {
    private static final String PAGE_URL =
            "https://papergames.io/en/t/create-tournament?game=Battleships";
    private static final By CUSTOMIZE_BUTTON = By.xpath(
            "//*[self::button or self::a or @role='button']"
                    + "[contains(normalize-space(.), 'Customize')]");
    private static final By BEST_OF_FIVE_OPTION = By.xpath(
            "//app-choice-group[@formcontrolname='maxGamesPerRound']"
                    + "//label[.//span[normalize-space(.)='Best of 5']]");
    private static final By SELECTED_BEST_OF_FIVE = By.xpath(
            "//app-choice-group[@formcontrolname='maxGamesPerRound']"
                    + "//label[contains(concat(' ', normalize-space(@class), ' '), "
                    + "' choice--selected ')][.//span[normalize-space(.)='Best of 5']]");
    private static final By FORMAT_SUMMARY = By.xpath(
            "//*[normalize-space(.)='Format' or normalize-space(.)='FORMAT']"
                    + "/parent::*[.//*[normalize-space(.)='Best of 5']]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Creates the page object.
     *
     * @param driver browser controlled by Selenium
     */
    public UserStory19(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Opens the tournament creation page. */
    public void open() {
        driver.get(PAGE_URL);
        wait.until(ExpectedConditions.elementToBeClickable(CUSTOMIZE_BUTTON));
    }

    /** Reveals the match customization controls. */
    public void revealCustomization() {
        wait.until(ExpectedConditions.elementToBeClickable(CUSTOMIZE_BUTTON)).click();
        wait.until(ExpectedConditions.elementToBeClickable(BEST_OF_FIVE_OPTION));
    }

    /** Selects the Best of 5 format. */
    public void selectBestOfFive() {
        wait.until(ExpectedConditions.elementToBeClickable(BEST_OF_FIVE_OPTION)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(SELECTED_BEST_OF_FIVE));
    }

    /**
     * Gets the selected format text.
     *
     * @return text of the selected option
     */
    public String selectedFormat() {
        WebElement selected = wait.until(
                ExpectedConditions.visibilityOfElementLocated(SELECTED_BEST_OF_FIVE));
        return selected.getText().trim();
    }

    /**
     * Reports whether FORMAT shows Best of 5.
     *
     * @return true when the summary is updated
     */
    public boolean formatSummaryShowsBestOfFive() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(FORMAT_SUMMARY))
                .isDisplayed();
    }
}
