package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 4 (Jogar Online / Adversário Aleatório)
 * na aplicação web Papergames.io (Battleship).
 * Encapsula os localizadores e as interações para iniciar a procura de um adversário online.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By consentButton = By.cssSelector(".fc-cta-consent");
    private final By playOnlineButton = By.cssSelector(".btn-secondary:nth-child(2)");
    private final By nicknameInput = By.cssSelector(".input-xl");

    /**
     * Construtor da classe Page Object UserStory4.
     *
     * @param driver Instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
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
     * Clica no botão "Play online" para procurar um adversário aleatório.
     */
    public void clickPlayOnline() {
        WebElement onlineBtn = wait.until(ExpectedConditions.elementToBeClickable(playOnlineButton));
        onlineBtn.click();
    }

    /**
     * Preenche o nickname caso o diálogo de registo de convidado seja apresentado
     * e confirma com a tecla Enter.
     *
     * @param nickname Nome de jogador a definir.
     */
    public void enterNicknameIfPrompted(String nickname) {
        try {
            WebElement input = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
            input.clear();
            input.sendKeys(nickname);
            input.sendKeys(Keys.ENTER);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(nicknameInput));
        } catch (Exception ignored) {
            // O diálogo de nickname não foi apresentado
        }
    }

    /**
     * Verifica se o processo de matchmaking ou entrada numa partida online foi iniciado,
     * confirmando que o botão inicial "Play online" deixou de estar visível ou que o URL mudou.
     *
     * @return true se a procura de adversário ou partida online iniciou; false caso contrário.
     */
    public boolean isOnlineMatchmakingStarted() {
        try {
            return wait.until(ExpectedConditions.or(
                    ExpectedConditions.invisibilityOfElementLocated(playOnlineButton),
                    ExpectedConditions.urlContains("/battleship/")
            ));
        } catch (Exception e) {
            return false;
        }
    }
}