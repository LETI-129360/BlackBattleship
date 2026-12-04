package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da UserStory21: contém o código JUnit que usa os métodos da Page Object Class {@link UserStory21}.
 */
class UserStory21Test {

    private WebDriver driver;
    private UserStory21 page;

    /** Inicializa o Chrome, maximiza a janela e cria o Page Object. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory21(driver);
    }

    /** Fecha o browser no final de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Verifica que sem nickname o diálogo se mantém aberto e que, com nickname, é possível continuar. */
    @Test
    void validarNicknameAntesDeJogarContraRobo() {
        page.openHomePage();
        page.clickBattleshipGame();
        page.pause(1000);
        page.clickPlayVsRobot();
        page.acceptConsentIfPresent();
        page.clickContinueWithoutNickname();
        assertTrue(page.isNicknameInputDisplayed(), "Sem nickname, o diálogo deve manter-se aberto.");
        page.typeNickname("Jogador129763");
        page.pause(1000);
        page.clickContinue();
        assertTrue(page.isNicknameDialogClosed(), "O diálogo de nickname devia fechar após confirmar.");
    }
}
