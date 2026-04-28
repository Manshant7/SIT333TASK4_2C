package sit707_week4;

import java.time.Duration;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BunningsLoginSeleniumTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String LOGIN_URL = "https://www.bunnings.com.au/login";

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testFailWhenUsernameIsEmptyButPasswordEntered() throws InterruptedException {
        openLoginPage();
        enterPassword("wrongpassword");
        clickLoginButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    @Test
    public void testFailWhenUsernameEnteredButPasswordEmpty() throws InterruptedException {
        openLoginPage();
        enterUsername("wrongemail");
        clickLoginButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    @Test
    public void testFailWhenUsernameAndPasswordAreInvalid() throws InterruptedException {
        openLoginPage();
        enterUsername("wrongemail");
        enterPassword("wrongpassword");
        clickLoginButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    private void openLoginPage() throws InterruptedException {
        driver.get(LOGIN_URL);
        Thread.sleep(6000);

        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("username")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("login-submit")));
    }

    private void enterUsername(String username) {
        WebElement usernameField = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("username"))
        );
        jsSetValue(usernameField, username);
    }

    private void enterPassword(String password) {
        WebElement passwordField = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("password"))
        );
        jsSetValue(passwordField, password);
    }

    private void clickLoginButton() throws InterruptedException {
        WebElement loginButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("login-submit"))
        );
        jsClick(loginButton);
        Thread.sleep(4000);
    }

    private void jsSetValue(WebElement element, String value) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        js.executeScript("arguments[0].value = arguments[1];", element, value);
        js.executeScript("arguments[0].dispatchEvent(new Event('input', {bubbles:true}));", element);
        js.executeScript("arguments[0].dispatchEvent(new Event('change', {bubbles:true}));", element);
    }

    private void jsClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        js.executeScript("arguments[0].click();", element);
    }
}