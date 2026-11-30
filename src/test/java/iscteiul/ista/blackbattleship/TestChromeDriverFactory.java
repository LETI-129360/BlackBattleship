package iscteiul.ista.blackbattleship;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Creates Chrome sessions shared by the acceptance tests.
 */
final class TestChromeDriverFactory {
    private TestChromeDriverFactory() {
    }

    /**
     * Creates Chrome in normal mode. Setting {@code selenium.headless=true}
     * enables headless execution for CI or command-line verification.
     *
     * @return a new Chrome WebDriver
     */
    static WebDriver create() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        if (Boolean.getBoolean("selenium.headless")) {
            options.addArguments(
                    "--headless=new",
                    "--disable-gpu",
                    "--disable-dev-shm-usage",
                    "--no-sandbox",
                    "--remote-debugging-pipe",
                    "--window-size=1920,1080"
            );
        }
        return new ChromeDriver(options);
    }
}
