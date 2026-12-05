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
 * Page Object correspondente a US11 - Consultar Loja de Avatares (Monstros).
 * Encapsula os elementos e acoes para navegar ate a categoria Monstros na loja do Papergames.
 */
public class UserStory11Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cartao da categoria "Monstros" na pagina da Loja.
     */
    @FindBy(css = ".box-shadow-1:nth-child(2) .w-75, img[alt='Monstros']")
    private WebElement monstersCategoryCard;

    /**
     * Breadcrumb com o titulo da categoria selecionada ("Monstros").
     */
    @FindBy(css = ".xng-breadcrumb-trail")
    private WebElement breadcrumbTrail;

    /**
     * Construtor que inicializa o WebDriver, a espera explicita e os elementos via PageFactory.
     *
     * @param driver instancia ativa do WebDriver
     */
    public UserStory11Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Clicar na seccao Loja do menu ou aceder diretamente a pagina da Loja.
     */
    public void openShop() {
        List<WebElement> shopLinks = driver.findElements(By.cssSelector("a[href*='/shop']"));
        if (!shopLinks.isEmpty() && shopLinks.get(0).isDisplayed()) {
            wait.until(ExpectedConditions.elementToBeClickable(shopLinks.get(0))).click();
        } else {
            driver.get("https://papergames.io/pt-br/shop");
        }
    }

    /**
     * Selecionar a categoria Monstros na loja.
     */
    public void selectMonstersCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(monstersCategoryCard)).click();
    }

    /**
     * Aguarda pela transicao para a pagina de avatares e obtem o texto do breadcrumb.
     *
     * @return texto visivel no breadcrumb da categoria
     */
    public String getCategoryBreadcrumbText() {
        wait.until(ExpectedConditions.urlContains("avatars"));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector(".xng-breadcrumb-trail"), "Monstros"));
        return breadcrumbTrail.getText().trim();
    }
}