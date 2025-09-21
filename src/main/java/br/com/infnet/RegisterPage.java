package br.com.infnet;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    @FindBy(name = "name")
    private WebElement nameInput;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement emailInput;

    @FindBy(xpath = "//button[contains(text(),'Signup')]")
    private WebElement signupBtn;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void registerUser(String name, String email) {
        nameInput.sendKeys(name);
        emailInput.sendKeys(email);
        signupBtn.click();
    }
}