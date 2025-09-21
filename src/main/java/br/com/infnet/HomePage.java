package br.com.infnet;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[contains(text(),'Signup / Login')]")
    private WebElement signupLoginBtn;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToLoginPage() {
        signupLoginBtn.click();
    }
}