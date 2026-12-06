package iscteiul.ista.blackbattleship;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object correspondente a US5 - Consultar Regras e Guias do Jogo.
 * Encapsula os elementos e acoes da pagina principal e da pagina de regras da Batalha Naval.
 */
public class UserStory5Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cartao do jogo Batalha Naval na pagina inicial do Papergames.
     */
    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private WebElement battleshipGameCard;

    /**
     * Cabecalho da seccao "Regras da Batalha Naval".
     */
    @FindBy(css = ".cms-content > h2:nth-child(2)")
    private WebElement rulesHeading;

    /**
     * Construtor que inicializa o WebDriver, a espera explicita e os elementos via PageFactory.
     *
     * @param driver instancia ativa do WebDriver
     */
    public UserStory5Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Selecionar o jogo Batalha Naval na pagina inicial.
     */
    public void selectBattleshipGame() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipGameCard)).click();
    }

    /**
     * Fazer scroll ate a seccao das regras da Batalha Naval.
     */
    public void scrollToRulesSection() {
        wait.until(ExpectedConditions.visibilityOf(rulesHeading));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", rulesHeading);
    }

    /**
     * Obtem o texto apresentado no cabecalho das regras da Batalha Naval.
     *
     * @return texto visivel do titulo das regras
     */
    public String getRulesHeadingText() {
        return wait.until(ExpectedConditions.visibilityOf(rulesHeading)).getText().trim();
    }
}