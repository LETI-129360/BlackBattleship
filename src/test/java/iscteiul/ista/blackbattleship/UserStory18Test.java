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
 * Acceptance test for US18 - Descrever um torneio.
 */
public class UserStory18Test {
    private WebDriver driver;
    private UserStory18 page;

    /** Starts a fresh Chrome session. */
    @BeforeEach
    void setUp() {
        driver = TestChromeDriverFactory.create();
        driver.manage().window().setSize(new Dimension(1920, 1032));
        page = new UserStory18(driver);
    }

    /** Closes Chrome after the test. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifies that the description updates the preview and character counter.
     */
    @Test
    void descriptionUpdatesPreviewAndCounter() {
        page.open();
        page.revealDescriptionField();
        page.enterDescription(UserStory18.DESCRIPTION);

        assertAll(
                () -> assertEquals(UserStory18.DESCRIPTION, page.descriptionValue(),
                        "The field should keep the entered description"),
                () -> assertTrue(page.descriptionIsVisibleInPreview(),
                        "The description should appear in the preview"),
                () -> assertEquals("18/1000", page.characterCounter(),
                        "The counter should match the description length")
        );
    }
}
