package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 3 (Jogar contra um Amigo / Sala Privada)
 * na aplicação web Papergames.io (Battleship).
 * Encapsula os localizadores e as interações para aceder à página de jogo com um amigo após definir o nickname.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By consentButton = By.cssSelector(".fc-cta-consent");
    private final By playWithFriendButton = By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");
    private final By nicknameInput = By.cssSelector(".input-xl");

    /**
     * Construtor da classe Page Object UserStory3.
     *
     * @param driver Instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory3(WebDriver driver) {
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
     * Clica no botão "Play with a friend" para iniciar o fluxo de partida privada.
     */
    public void clickPlayWithFriend() {
        WebElement friendBtn = wait.until(ExpectedConditions.elementToBeClickable(playWithFriendButton));
        friendBtn.click();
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
     * Verifica se o utilizador entrou na página da sala privada após confirmar o nickname,
     * confirmando que o botão inicial deixou de estar visível ou que o URL mudou.
     *
     * @return true se entrou na sala privada com sucesso; false caso contrário.
     */
    public boolean isPrivateRoomEntered() {
        try {
            return wait.until(ExpectedConditions.or(
                    ExpectedConditions.invisibilityOfElementLocated(playWithFriendButton),
                    ExpectedConditions.urlContains("/r/"),
                    ExpectedConditions.urlContains("/battleship/")
            ));
        } catch (Exception e) {
            return false;
        }
    }
}