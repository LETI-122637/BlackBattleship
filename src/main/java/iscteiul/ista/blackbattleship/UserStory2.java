package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 2 (Jogar contra um Robot)
 * na aplicação web Papergames.io (Battleship).
 * Encapsula os localizadores e as interações necessárias para iniciar uma partida contra o computador.
 */
public class UserStory2 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By consentButton = By.cssSelector(".fc-cta-consent");
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInput = By.cssSelector(".input-xl");

    /**
     * Construtor da classe Page Object UserStory2.
     *
     * @param driver Instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo Batalha Naval no Papergames.io.
     */
    public void openPage() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Aceita o aviso de consentimento de cookies, caso este seja apresentado.
     */
    public void acceptCookiesIfPresent() {
        try {
            WebElement consentBtn = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(consentButton));
            consentBtn.click();
        } catch (Exception ignored) {
            // O banner de cookies não apareceu ou já foi aceite
        }
    }

    /**
     * Clica no botão "Play vs robot" para iniciar uma partida contra o computador.
     */
    public void clickPlayVsRobot() {
        WebElement robotBtn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        robotBtn.click();
    }

    /**
     * Preenche o nickname caso o diálogo de registo de convidado seja apresentado
     * após clicar em jogar contra o robot.
     *
     * @param nickname Nome de jogador a definir.
     */
    public void enterNicknameIfPrompted(String nickname) {
        try {
            WebElement input = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
            input.clear();
            input.sendKeys(nickname);
            input.sendKeys(Keys.ENTER);
        } catch (Exception ignored) {
            // O nickname já estava definido
        }
    }

    /**
     * Verifica se a partida contra o robot foi iniciada com sucesso,
     * confirmando que o botão inicial "Play vs robot" deixou de estar visível
     * ou que o URL mudou para uma sala de jogo.
     *
     * @return true se a transição para a partida ocorreu; false caso contrário.
     */
    public boolean isMatchStarted() {
        try {
            return wait.until(ExpectedConditions.or(
                    ExpectedConditions.invisibilityOfElementLocated(playVsRobotButton),
                    ExpectedConditions.urlContains("/battleship/")
            ));
        } catch (Exception e) {
            return false;
        }
    }
}