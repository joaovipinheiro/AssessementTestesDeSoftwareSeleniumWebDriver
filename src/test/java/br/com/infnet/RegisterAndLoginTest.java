package br.com.infnet;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import java.time.Duration;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RegisterAndLoginTest {

    private static WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginPage loginPage;

    private final String baseUrl = "https://automationexercise.com";
    private final String validEmail = "teste" + System.currentTimeMillis() + "@mail.com";
    private final String validPassword = "123456";

    @BeforeAll
    public static void setupClass() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @BeforeEach
    public void setupTest() {
        driver.get(baseUrl);
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test
    @Order(1)
    public void testRegisterNewUser() {
        try {
            homePage.goToLoginPage();
            registerPage.registerUser("João QA", validEmail);
            Assertions.assertTrue(driver.getPageSource().contains("Enter Account Information"));
        } catch (Exception e) {
            ScreenshotUtil.captureScreenshot(driver, "testRegisterNewUser");
            Assertions.fail("Falha no teste: " + e.getMessage());
        }
    }

    @Test
    @Order(2)
    public void testLoginWithValidCredentials() {
        try {
            homePage.goToLoginPage();
            loginPage.login(validEmail, validPassword);
            Assertions.assertTrue(driver.getPageSource().contains("Logged in as"));
        } catch (Exception e) {
            ScreenshotUtil.captureScreenshot(driver, "testLoginWithValidCredentials");
            Assertions.fail("Falha no teste: " + e.getMessage());
        }
    }

    @Test
    @Order(3)
    public void testLoginWithInvalidCredentials() {
        try {
            homePage.goToLoginPage();
            loginPage.login("fakeuser@mail.com", "wrongpass");
            Assertions.assertEquals("Your email or password is incorrect!", loginPage.getErrorMessage());
        } catch (Exception e) {
            ScreenshotUtil.captureScreenshot(driver, "testLoginWithInvalidCredentials");
            Assertions.fail("Falha no teste: " + e.getMessage());
        }
    }

    @AfterAll
    public static void teardownClass() {
        if (driver != null) {
            driver.quit();
        }
    }
}