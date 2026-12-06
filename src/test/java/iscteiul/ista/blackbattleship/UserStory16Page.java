package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserStory16Page {
    private WebDriver driver;

    @FindBy(xpath = "//img[contains(@class, 'avatar')] | //div[contains(@class, 'profile')] | //div[contains(@class, 'user-info')]")
    private WebElement profileIcon;

    @FindBy(xpath = "//button[contains(text(), 'Logout')] | //a[contains(text(), 'Logout')] | //span[contains(text(), 'Logout')]")
    private WebElement logoutBtn;

    public UserStory16Page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickProfile() {
        profileIcon.click();
    }

    public boolean isLogoutVisible() {
        return logoutBtn.isDisplayed();
    }
}