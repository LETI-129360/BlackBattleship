package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Acceptance test for US19 - Escolher o formato das partidas.
 */
public class UserStory19Test {
    private WebDriver driver;
    private UserStory19 page;

    /** Starts a fresh Chrome session. */
    @BeforeEach
    void setUp() {
        driver = TestChromeDriverFactory.create();
        driver.manage().window().setSize(new Dimension(1920, 1032));
        page = new UserStory19(driver);
    }

    /** Closes Chrome after the test. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifies the Best of 5 selection and the FORMAT summary.
     */
    @Test
    void bestOfFiveUpdatesSelectionAndFormatSummary() {
        page.open();
        page.revealCustomization();
        page.selectBestOfFive();

        assertAll(
                () -> assertEquals("Best of 5", page.selectedFormat(),
                        "Best of 5 should remain selected"),
                () -> assertTrue(page.formatSummaryShowsBestOfFive(),
                        "The FORMAT summary should show Best of 5")
        );
    }
}
