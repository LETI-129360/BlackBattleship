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
 * Acceptance test for US20 - Definir o tempo por jogador.
 */
public class UserStory20Test {
    private WebDriver driver;
    private UserStory20 page;

    /** Starts a fresh Chrome session. */
    @BeforeEach
    void setUp() {
        driver = TestChromeDriverFactory.create();
        driver.manage().window().setSize(new Dimension(1920, 1032));
        page = new UserStory20(driver);
    }

    /** Closes Chrome after the test. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifies the two-minute selection and the TIME / PLAYER summary.
     */
    @Test
    void twoMinutesUpdatesSelectionAndTimePerPlayerSummary() {
        page.open();
        page.revealCustomization();
        page.selectTwoMinutesPerPlayer();

        assertAll(
                () -> assertEquals("2 minutes", page.selectedTimePerPlayer(),
                        "2 minutes should remain selected"),
                () -> assertTrue(page.timePerPlayerSummaryShowsTwoMinutes(),
                        "The TIME / PLAYER summary should show 2 minutes")
        );
    }
}
