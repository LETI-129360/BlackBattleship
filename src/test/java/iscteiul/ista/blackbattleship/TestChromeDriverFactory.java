package iscteiul.ista.blackbattleship;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Creates browser sessions shared by the acceptance tests.
 * Chrome is used by default; Firefox can be selected with
 * {@code -Dselenium.browser=firefox}.
 */
final class TestChromeDriverFactory {
    private TestChromeDriverFactory() {
    }

    /**
     * Creates a browser in normal mode. Setting {@code selenium.headless=true}
     * enables headless execution for CI or command-line verification. Unless
     * Firefox is explicitly selected, this method creates Chrome as required
     * by the laboratory guide.
     *
     * @return a new WebDriver
     */
    static WebDriver create() {
        if ("firefox".equalsIgnoreCase(System.getProperty("selenium.browser"))) {
            return createFirefoxDriver();
        }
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

    private static WebDriver createFirefoxDriver() {
        FirefoxOptions options = new FirefoxOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        if (Boolean.getBoolean("selenium.headless")) {
            options.addArguments("-headless");
        }
        return new FirefoxDriver(options);
    }
}
