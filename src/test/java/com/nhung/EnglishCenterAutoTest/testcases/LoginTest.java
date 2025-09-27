package com.nhung.EnglishCenterAutoTest.testcases;

import com.nhung.EnglishCenterAutoTest.pages.LoginPage;
import com.nhung.commons.BaseTest;
import nhunAutomation.utils.LogUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.sql.DriverManager;

public class LoginTest extends BaseTest {
    LoginPage loginPage;

    //Case Đăng nhập thành công
    @Test
    public void testLoginSuccess() {
        LogUtils.info("Chạy testcase Login thành công");
        loginPage = new LoginPage(driver);
        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();
        LogUtils.info("Kết thúc testcase Login thành công" +
                "\n--------------------------------------------------");
    }

    //Case Đăng nhập khi bỏ trống username và password
    @Test
    public void testLoginWithBlankUserNameAndPassword() {
        LogUtils.info("Chạy testcase Login khi bỏ trống username và password");
        loginPage = new LoginPage(driver);
        loginPage.login("", "");
        loginPage.verifyBlankError();
        LogUtils.info("Kết thúc testcase Login khi bỏ trống username và password" +
                "\n--------------------------------------------------");
    }

    //Case Đăng nhập khi bỏ trống username
    @Test
    public void testLoginWithBlankUserName() {
        LogUtils.info("Chạy testcase Login khi bỏ trống username");
        loginPage = new LoginPage(driver);
        loginPage.login("", "a123456");
        loginPage.verifyBlankError();
        LogUtils.info("Kết thúc testcase Login khi bỏ trống username" +
                "\n--------------------------------------------------");
    }

    //Case Đăng nhập khi bỏ trống password
    @Test
    public void testLoginWithBlankPassword() {
        LogUtils.info("Chạy testcase Login khi bỏ trống password");
        loginPage = new LoginPage(driver);
        loginPage.login("manager01", "");
        loginPage.verifyBlankError();
        LogUtils.info("Kết thúc testcase Login khi bỏ trống password" +
                "\n--------------------------------------------------");
    }

    //Case Đăng nhập với username và password không đúng
    @Test
    public void testLoginWithWrongUserNameAndPassword() {
        LogUtils.info("Chạy testcase Login khi nhập sai username và password");
        loginPage = new LoginPage(driver);
        loginPage.login("abcdef", "123456");
        loginPage.verifyAuthError();
        LogUtils.info("Kết thúc testcase Login khi nhập sai username và password" +
                "\n--------------------------------------------------");
    }

    //Case Đăng nhập với username không đúng
    @Test
    public void testLoginWithWrongUserName() {
        LogUtils.info("Chạy testcase Login khi nhập sai username");
        loginPage = new LoginPage(driver);
        loginPage.login("manager", "a123456");
        loginPage.verifyAuthError();
        LogUtils.info("Kết thúc testcase Login khi nhập sai username" +
                "\n--------------------------------------------------");
    }

    //Case Đăng nhập với password không đúng
    @Test
    public void testLoginWithWrongPassword() {
        LogUtils.info("Chạy testcase Login khi nhập sai password");
        loginPage = new LoginPage(driver);
        loginPage.login("manager01", "123456");
        loginPage.verifyAuthError();
        LogUtils.info("Kết thúc testcase Login khi nhập sai password" +
                "\n--------------------------------------------------");
    }

    @AfterMethod
    public void takeScreenshot(ITestResult result) {
        // Khởi tạo đối tượng result thuộc ITestResult để lấy trạng thái và tên của từng Step
        // Ở đây sẽ so sánh điều kiện nếu testcase passed hoặc failed
        // passed = SUCCESS và failed = FAILURE
        if (ITestResult.FAILURE == result.getStatus()) {
            try {
                // Tạo tham chiếu của TakesScreenshot
                TakesScreenshot ts = (TakesScreenshot) DriverManager.getDrivers();
                // Gọi hàm capture screenshot - getScreenshotAs
                File source = ts.getScreenshotAs(OutputType.FILE);
                // Kiểm tra folder tồn tại. Nếu không thì tạo mới folder
                File theDir = new File("./screenshots/");
                if (!theDir.exists()) {
                    theDir.mkdirs();
                }
                // result.getName() lấy tên của test case xong gán cho tên File chụp màn hình. Giống reflect Method
                FileHandler.copy(source, new File("./screenshots/" + result.getName() + ".png"));
                System.out.println("Screenshot success: " + result.getName());
            } catch (Exception e) {
                System.out.println("Exception while taking screenshot " + e.getMessage());
            }
        }
    }
}
