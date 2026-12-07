package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object correspondente a US8 - Criar um Torneio.
 * Encapsula os elementos e acoes para navegar ate a pagina de criacao de torneios de Batalha Naval.
 */
public class UserStory8Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cartao do jogo Batalha Naval na pagina inicial do Papergames.
     */
    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private WebElement battleshipGameCard;

    /**
     * Botao para aceder a criacao de torneio na pagina da Batalha Naval.
     */
    @FindBy(css = ".position-relative > .front")
    private WebElement createTournamentButton;

    /**
     * Titulo principal da pagina de criacao de torneio.
     */
    @FindBy(css = "h1")
    private WebElement createTournamentHeading;

    /**
     * Construtor que inicializa o WebDriver, a espera explicita e os elementos via PageFactory.
     *
     * @param driver instancia ativa do WebDriver
     */
    public UserStory8Page(WebDriver driver) {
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
     * Clicar no botao para criar torneio.
     */
    public void clickCreateTournamentButton() {
        wait.until(ExpectedConditions.elementToBeClickable(createTournamentButton)).click();
    }

    /**
     * Aguarda pela transicao de pagina e obtem o texto do cabecalho da criacao de torneio.
     *
     * @return texto visivel do titulo principal
     */
    public String getCreateTournamentHeadingText() {
        wait.until(ExpectedConditions.urlContains("tournament"));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h1"), "Criação do torneio"));
        return createTournamentHeading.getText().trim();
    }
}