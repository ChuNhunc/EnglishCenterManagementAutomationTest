package com.nhung.EnglishCenterAutoTest.pages;

import nhunAutomation.utils.LogUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By username = By.id("username");
    private By password = By.id("password");
    private By loginButton = By.id("login-btn");
    private By blankError = By.className("blank-error");
    private By authError = By.className("auth-error");

    //Hàm khởi tạo
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
    }

    //Nhập username
    private void setUserName(String userName) {
        LogUtils.info("Nhập username: " + userName);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(this.username));
            driver.findElement(username).sendKeys(userName);
            LogUtils.info("Nhập username thành công: " + userName);
        } catch (AssertionError e) {
            LogUtils.error("Nhập username failed: " + e.getMessage());
            throw e;
        }
    }

    private void setPassword(String password) {
        LogUtils.info("Nhập password: " + password);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(this.password));
            driver.findElement(this.password).sendKeys(password);
            LogUtils.info("Nhâp password thành công: " + password);
        } catch (AssertionError e) {
            LogUtils.error("Nhập password failed: " + e.getMessage());
            throw e;
        }
    }

    //Nhấn nút đăng nhập
    private void clickLoginButton() {
        LogUtils.info("Click login button" + this.loginButton);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            driver.findElement(loginButton).click();
            LogUtils.info("Click login button thành công");
        } catch (AssertionError e) {
            LogUtils.error("Click login button failed: " + e.getMessage());
            throw e;
        }
    }

    //Kiểm tra đăng nhập thành công
    public void verifyLoginSuccess() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            Assert.assertFalse(driver.getCurrentUrl().contains("login"),
                    "FAIL. Vẫn đang ở trang Login");
            LogUtils.info("Test case passed: User successfully logged in.");
        } catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    //Kiểm tra err msg đã được hiển thị chưa
    public void verifyBlankError() {
        Assert.assertTrue(driver.getCurrentUrl().contains("login"),
                "FAIL. Không còn ở trang Login");
        try {
            String blankErrorCssValue = driver.findElement(blankError)
                    .getCssValue("display");
            Assert.assertEquals(blankErrorCssValue, "flex");
            LogUtils.info("Test case passed: Blank error message được hiển thị.");
        }catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    //Kiểm tra err msg đã được hiển thị chưa
    public void verifyAuthError() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            String authErrorCssValue = driver.findElement(authError)
                    .getCssValue("display");
            Assert.assertEquals(authErrorCssValue, "flex");
            LogUtils.info("Test case passed: Authentication error message được hiển thị.");
        }catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    //Thực hiện đăng nhập
    public void login(String username, String password) {
        //https://crm.anhtester.com/admin/authentication
        driver.get("http://localhost:3000/login");
        setUserName(username);
        setPassword(password);
        clickLoginButton();
    }


}
