package iscteiul.ista.blackbattleship.suite113146.support;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Allure;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;

import java.io.ByteArrayInputStream;

/** Configuração e evidências comuns da TestSuite_113146. */
public abstract class SelenideSuiteTestBase {
    private static final String ALLURE_LISTENER = "allure-113146";

    /** Configura o browser e o listener Allure antes de cada cenário. */
    @BeforeEach
    public void setUp() {
        Configuration.browser = System.getProperty("selenide.browser", "chrome");
        Configuration.headless = Boolean.getBoolean("selenide.headless");
        Configuration.browserSize = "1920x1032";
        Configuration.pageLoadStrategy = "eager";
        Configuration.pageLoadTimeout = 60_000;
        Configuration.timeout = 15_000;
        Configuration.reportsFolder = "target/selenide/113146";

        SelenideLogger.addListener(ALLURE_LISTENER, new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    /** Guarda a evidência final e encerra o browser depois de cada cenário. */
    @AfterEach
    public void tearDown() {
        try {
            if (WebDriverRunner.hasWebDriverStarted()) {
                Allure.addAttachment("URL final", "text/plain", WebDriverRunner.url());
                byte[] screenshot = Selenide.screenshot(OutputType.BYTES);
                if (screenshot != null) {
                    Allure.addAttachment("Ecrã final", "image/png",
                            new ByteArrayInputStream(screenshot), ".png");
                }
            }
        } finally {
            Selenide.closeWebDriver();
            SelenideLogger.removeListener(ALLURE_LISTENER);
        }
    }
}
