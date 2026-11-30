package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Acceptance test for US05 - Consultar as regras.
 */
public class UserStory5Test {
    private WebDriver driver;
    private UserStory5 page;

    /** Starts a fresh Chrome session. */
    @BeforeEach
    void setUp() {
        driver = TestChromeDriverFactory.create();
        driver.manage().window().setSize(new Dimension(1467, 865));
        page = new UserStory5(driver);
    }

    /** Closes Chrome after the test. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifies the board size, fleet size and victory condition in the rules.
     */
    @Test
    void rulesDescribeTheBattleshipGame() {
        page.open();

        assertAll(
                () -> assertTrue(page.rulesHeadingIsVisible(),
                        "The rules heading should be visible"),
                () -> assertTrue(page.rulesMentionTenByTenGrid(),
                        "The rules should mention a 10x10 grid"),
                () -> assertTrue(page.rulesMentionFiveShips(),
                        "The rules should mention five ships"),
                () -> assertTrue(page.rulesExplainVictoryCondition(),
                        "The rules should explain how a player wins")
        );
    }
}
