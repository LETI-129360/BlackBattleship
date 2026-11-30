package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for US20 - Definir o tempo por jogador.
 */
public class UserStory20 {
    private static final String PAGE_URL =
            "https://papergames.io/en/t/create-tournament?game=Battleships";
    private static final By CUSTOMIZE_BUTTON = By.xpath(
            "//*[self::button or self::a or @role='button']"
                    + "[contains(normalize-space(.), 'Customize')]");
    private static final By TWO_MINUTES_OPTION = By.xpath(
            "//app-choice-group[.//span[normalize-space(.)='2 minutes']]"
                    + "//label[.//span[normalize-space(.)='2 minutes']]");
    private static final By SELECTED_TWO_MINUTES = By.xpath(
            "//app-choice-group[.//span[normalize-space(.)='2 minutes']]"
                    + "//label[contains(concat(' ', normalize-space(@class), ' '), "
                    + "' choice--selected ')][.//span[normalize-space(.)='2 minutes']]");
    private static final By TIME_PER_PLAYER_SUMMARY = By.xpath(
            "//*[normalize-space(.)='Time / player' or normalize-space(.)='TIME / PLAYER']"
                    + "/parent::*[.//*[normalize-space(.)='2 minutes']]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Creates the page object.
     *
     * @param driver browser controlled by Selenium
     */
    public UserStory20(WebDriver driver) {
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
        wait.until(ExpectedConditions.visibilityOfElementLocated(TWO_MINUTES_OPTION));
    }

    /** Selects two minutes per player. */
    public void selectTwoMinutesPerPlayer() {
        wait.until(ExpectedConditions.elementToBeClickable(TWO_MINUTES_OPTION)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(SELECTED_TWO_MINUTES));
    }

    /**
     * Gets the text of the selected time option.
     *
     * @return selected time text
     */
    public String selectedTimePerPlayer() {
        WebElement selected = wait.until(
                ExpectedConditions.visibilityOfElementLocated(SELECTED_TWO_MINUTES));
        return selected.getText().trim();
    }

    /**
     * Reports whether TIME / PLAYER shows two minutes.
     *
     * @return true when the summary is updated
     */
    public boolean timePerPlayerSummaryShowsTwoMinutes() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(TIME_PER_PLAYER_SUMMARY))
                .isDisplayed();
    }
}
