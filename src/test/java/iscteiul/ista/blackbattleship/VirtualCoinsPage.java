package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class VirtualCoinsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentButton =
            By.xpath("//button[normalize-space()='Consent']");

    private final By shopLink =
            By.linkText("Loja");

    private final By virtualCoins =
            By.cssSelector(".box-shadow-1:nth-child(1) h3");

    private final By breadcrumb =
            By.cssSelector(".xng-breadcrumb-trail");

    public VirtualCoinsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://papergames.io/pt-br/");
    }

    public void acceptConsent() {
        try {
            WebDriverWait consentWait = new WebDriverWait(
                    driver, Duration.ofSeconds(5));

            consentWait.until(ExpectedConditions
                    .elementToBeClickable(consentButton)).click();

        } catch (TimeoutException e) {
            // Consentimento não apresentado
        }
    }

    public void openShop() {
        wait.until(ExpectedConditions
                .elementToBeClickable(shopLink)).click();
    }

    public void openVirtualCoins() {
        wait.until(ExpectedConditions
                .elementToBeClickable(virtualCoins)).click();
    }

    public String getBreadcrumbText() {
        wait.until(ExpectedConditions
                .textToBe(breadcrumb, "Moedas"));

        return driver.findElement(breadcrumb).getText();
    }
}