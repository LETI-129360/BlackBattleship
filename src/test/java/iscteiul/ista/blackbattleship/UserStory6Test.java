package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da UserStory6: contém o código JUnit que usa os métodos da Page Object Class {@link UserStory6}.
 */
class UserStory6Test {

    private WebDriver driver;
    private UserStory6 page;

    /** Inicializa o Chrome, maximiza a janela e cria o Page Object. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory6(driver);
    }

    /** Fecha o browser no final de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Escolhe Battleship, joga contra o robô, aceita o consentimento e confirma o nome de jogador. */
    @Test
    void jogarContraRoboComConsentimento() {
        page.openHomePage();
        page.clickBattleshipGame();
        page.pause(1000);
        page.clickPlayVsRobot();
        page.acceptConsentIfPresent();
        page.typeNickname("Jogador129763");
        page.pause(1000);
        page.clickContinue();
        assertTrue(page.isNicknameDialogClosed(), "O diálogo de nickname devia fechar após confirmar.");
    }
}