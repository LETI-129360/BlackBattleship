package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da UserStory2: contém o código JUnit que usa os métodos da Page Object Class {@link UserStory2}.
 */
class UserStory2Test {

    private WebDriver driver;
    private UserStory2 page;

    /** Inicializa o Chrome, maximiza a janela e cria o Page Object. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory2(driver);
    }

    /** Fecha o browser no final de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Recusa o consentimento, escolhe Battleship, joga contra o robô e confirma o nome de jogador. */
    @Test
    void recusarConsentimentoEJogarContraRobo() {
        page.openHomePage();
        page.rejectConsent();
        page.pause(1000);
        page.clickBattleshipGame();
        page.pause(1000);
        page.clickPlayVsRobot();
        page.typeNickname("Lab5Jogador129763");
        page.pause(1000);
        page.clickContinue();
        assertTrue(page.isNicknameDialogClosed(), "O diálogo de nickname devia fechar após confirmar.");
    }
}