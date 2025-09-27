package com.nhung.EnglishCenterAutoTest.testcases;

import com.nhung.EnglishCenterAutoTest.pages.AddClassPage;
import com.nhung.EnglishCenterAutoTest.pages.AddStudentPage;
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

public class AddClassTest extends BaseTest {
    LoginPage loginPage;
    AddClassPage addClassPage;

    @Test
    public void addClassSuccess() {
        LogUtils.info("Run addClassSuccess test");
        loginPage = new LoginPage(driver);
        addClassPage = new AddClassPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/createclass");

        addClassPage.verifyCreateClassSuccess(
                "I651",
                "COMMUNICATION",
                "Do Thi Thu Huong",
                20,
                "2025-May-24",
                "2025-June-24"
        );
    }

    @Test
    public void ClickSaveWhenLeaveAllFieldNull() {
        LogUtils.info("Run ClickSaveWhenLeaveAllFieldNull test");
        loginPage = new LoginPage(driver);
        addClassPage = new AddClassPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/createclass");

        addClassPage.verifyClickSaveBtnWithAllNullField();
    }

    @Test
    public void ClickSaveWhenStudentNumberLessThanZero() {
        LogUtils.info("Run ClickSaveWhenStudentNumberLessThanZero test");
        loginPage = new LoginPage(driver);
        addClassPage = new AddClassPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/createclass");
        addClassPage.VerifyClickSaveBtnWithStudentNumberLessThanZero();
    }

    @Test
    public void ClickSaveWhenStudentNumberIsDouble() {
        LogUtils.info("Run ClickSaveWhenStudentNumberIsDouble test");
        loginPage = new LoginPage(driver);
        addClassPage = new AddClassPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/createclass");
        addClassPage.VerifyClickSaveBtnWithStudentNumberIsNonInterger();
    }

    @Test
    public void verifyEndDateBeforeStartDate() {
        LogUtils.info("Run verifyEndDateBeforeStartDate test");
        loginPage = new LoginPage(driver);
        addClassPage = new AddClassPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/createclass");
        addClassPage.verifySelectEndDateBeforeStartDate();
    }

    @Test
    public void verifyClickCancelBtn() {
        LogUtils.info("Run verifyClickCancelBtn test");
        loginPage = new LoginPage(driver);
        addClassPage = new AddClassPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/createclass");
        addClassPage.verifyClickCancelBtn();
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
