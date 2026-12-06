package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class UserStory6Page {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//button[contains(., 'Play vs robot')] | //div[contains(text(), 'Play vs robot')]")
    private WebElement playVsRobotBtn;

    public UserStory6Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickPlayVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotBtn)).click();
    }

    public boolean isGameStarted() {
        try {
            wait.until(ExpectedConditions.urlContains("game"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}