package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for US18 - Descrever um torneio.
 */
public class UserStory18 {
    /** Description used by the recorded acceptance scenario. */
    public static final String DESCRIPTION = "Torneio do grupo 7";

    private static final String PAGE_URL =
            "https://papergames.io/en/t/create-tournament?game=Battleships";
    private static final By ADD_DESCRIPTION_BUTTON = By.cssSelector(
            ".tf__field:nth-child(3) > .btn");
    private static final By DESCRIPTION_FIELD = By.id("tf-desc");
    private static final By DESCRIPTION_PREVIEW = By.xpath(
            "//*[not(self::textarea) and not(.//textarea) "
                    + "and normalize-space(.)='Torneio do grupo 7']");
    private static final By CHARACTER_COUNTER = By.xpath(
            "//*[translate(normalize-space(.), ' ', '')='18/1000']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Creates the page object.
     *
     * @param driver browser controlled by Selenium
     */
    public UserStory18(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Opens the tournament creation page. */
    public void open() {
        driver.get(PAGE_URL);
        wait.until(ExpectedConditions.elementToBeClickable(ADD_DESCRIPTION_BUTTON));
    }

    /** Reveals the optional description field. */
    public void revealDescriptionField() {
        wait.until(ExpectedConditions.elementToBeClickable(ADD_DESCRIPTION_BUTTON)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(DESCRIPTION_FIELD));
    }

    /**
     * Enters a description and dispatches the input event expected by the page.
     *
     * @param description description to enter
     */
    public void enterDescription(String description) {
        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(DESCRIPTION_FIELD));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1]; "
                        + "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));",
                field,
                description
        );
        wait.until(ExpectedConditions.attributeToBe(DESCRIPTION_FIELD, "value", description));
    }

    /**
     * Gets the value stored in the description field.
     *
     * @return current description value
     */
    public String descriptionValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(DESCRIPTION_FIELD))
                .getAttribute("value");
    }

    /**
     * Reports whether the description is visible in the preview.
     *
     * @return true when the preview contains the recorded description
     */
    public boolean descriptionIsVisibleInPreview() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(DESCRIPTION_PREVIEW))
                .isDisplayed();
    }

    /**
     * Gets the normalized character counter.
     *
     * @return counter without spaces
     */
    public String characterCounter() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(CHARACTER_COUNTER))
                .getText()
                .replace(" ", "");
    }
}
