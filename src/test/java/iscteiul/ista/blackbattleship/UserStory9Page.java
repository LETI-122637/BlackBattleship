package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class UserStory9Page {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[contains(@href, 'tournaments')] | //span[contains(text(), 'Tournament')] | //a[contains(., 'Tournaments')]")
    private WebElement tournamentsMenu;

    public UserStory9Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickTournaments() {
        wait.until(ExpectedConditions.elementToBeClickable(tournamentsMenu)).click();
    }

    public boolean isTournamentsPage() {
        try {
            wait.until(ExpectedConditions.urlContains("tournament"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}