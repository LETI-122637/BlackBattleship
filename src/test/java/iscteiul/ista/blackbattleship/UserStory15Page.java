package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserStory15Page {
    private WebDriver driver;

    @FindBy(xpath = "//input[contains(@placeholder, 'message')] | //textarea[contains(@placeholder, 'message')] | //div[contains(@class, 'chat-input')]")
    private WebElement chatInput;

    public UserStory15Page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isChatPresent() {
        return chatInput.isDisplayed();
    }
}