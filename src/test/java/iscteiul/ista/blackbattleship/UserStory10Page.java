package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object correspondente a US10 - Consultar Historico de Partidas.
 * Encapsula os elementos e acoes para aceder ao historico de partidas no Papergames.
 */
public class UserStory10Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cabecalho principal da pagina de historico de partidas.
     */
    @FindBy(css = ".mb-0")
    private WebElement historyHeading;

    /**
     * Construtor que inicializa o WebDriver, a espera explicita e os elementos via PageFactory.
     *
     * @param driver instancia ativa do WebDriver
     */
    public UserStory10Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Selecionar o Historico no menu de navegacao ou aceder diretamente a pagina de historico.
     */
    public void clickHistoryLink() {
        List<WebElement> links = driver.findElements(By.cssSelector("a[href*='match-history']"));
        if (!links.isEmpty() && links.get(0).isDisplayed()) {
            wait.until(ExpectedConditions.elementToBeClickable(links.get(0))).click();
        } else {
            driver.get("https://papergames.io/pt-br/match-history");
        }
    }

    /**
     * Aguarda pela transicao para a pagina de historico e obtem o texto do cabecalho visivel.
     *
     * @return texto visivel do cabecalho da pagina
     */
    public String getHistoryHeadingText() {
        wait.until(ExpectedConditions.urlContains("match-history"));
        wait.until(driver -> {
            List<WebElement> elements = driver.findElements(By.cssSelector(".mb-0, h1"));
            return elements.stream().anyMatch(el -> el.isDisplayed() && !el.getText().trim().isEmpty());
        });
        List<WebElement> elements = driver.findElements(By.cssSelector(".mb-0, h1"));
        return elements.stream()
                .filter(el -> el.isDisplayed() && !el.getText().trim().isEmpty())
                .findFirst()
                .map(el -> el.getText().trim())
                .orElse("");
    }
}