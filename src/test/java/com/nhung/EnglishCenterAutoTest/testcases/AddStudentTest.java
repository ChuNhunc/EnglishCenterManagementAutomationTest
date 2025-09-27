package com.nhung.EnglishCenterAutoTest.testcases;

import com.nhung.EnglishCenterAutoTest.pages.AddStudentPage;
import com.nhung.EnglishCenterAutoTest.pages.ApplicationList;
import com.nhung.EnglishCenterAutoTest.pages.LoginPage;
import com.nhung.commons.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.sql.DriverManager;

public class AddStudentTest extends BaseTest {
    LoginPage loginPage;
    AddStudentPage addStudentPage;

    // Test case 1: Verify that the user can add a student with valid information
    @Test
    public void handleSuccessCreateStudent() {
        loginPage = new LoginPage(driver);
        addStudentPage = new AddStudentPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/studentmanagement/createstudent");

        addStudentPage.verifiedSuccessCreateStudent(
                "Nguyen Thu Ngoc",
                "2000-January-01",
                "thungoc@gmail.com",
                "0123456789",
                "123 Nguyen Van Cu"
        );
    }
    // Test case 2: Verify that the user cannot add a student with an empty full name
    @Test
    public void handleSuccessCreateStudentWithNullFullName() {
        loginPage = new LoginPage(driver);
        addStudentPage = new AddStudentPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/studentmanagement/createstudent");

        addStudentPage.createStudentWithNullFullName(
                "2000-January-01",
                "thungoc@gmail.com",
                "0123456789",
                "123 Nguyen Van Cu"
        );
    }
    // Test case 3: Verify that the user cannot add a student with an invalid email format
    @Test
    public void handleSuccessCreateStudentWithInvalidEmail() {
        loginPage = new LoginPage(driver);
        addStudentPage = new AddStudentPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/studentmanagement/createstudent");

        addStudentPage.createStudentWithInvalidEmail(
                "Nguyen Thu Ngoc",
                "2000-January-01",
                "0123456789",
                "123 Nguyen Van Cu"
        );
    }

    @Test
    public void handleSuccessCreateStudentWithNullEmail() {
        loginPage = new LoginPage(driver);
        addStudentPage = new AddStudentPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/studentmanagement/createstudent");

        addStudentPage.createStudentWithNullEmail(
                "Nguyen Thu Ngoc",
                "2000-January-01",
                "0123456789",
                "123 Nguyen Van Cu"
        );
    }
    // Test case 4: Verify that the user cannot add a student with an empty phone number
    @Test
    public void handleCreateStudentWithNullPhoneNumber() {
        loginPage = new LoginPage(driver);
        addStudentPage = new AddStudentPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/studentmanagement/createstudent");

        addStudentPage.createStudentWithNullPhoneNumber(
                "Nguyen Thu Ngoc",
                "2000-January-01",
                "thungoc@gmail.com",
                "123 Nguyen Van Cu"
        );
    }
    // Test case 5: Verify that the user cannot add a student with an invalid phone number format
    @Test
    public void handleCreateStudentWithPhoneNumberMoreThan10Digit() {
        loginPage = new LoginPage(driver);
        addStudentPage = new AddStudentPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/studentmanagement/createstudent");

        addStudentPage.verifiedSuccessCreateStudent(
                "Nguyen Thu Ngoc",
                "2000-January-01",
                "thungoc@gmail.com",
                "0123456789999",
                "123 Nguyen Van Cu"
        );
    }
    @Test
    public void handleCreateStudentWithPhoneNumberLessThan10Digit() {
        loginPage = new LoginPage(driver);
        addStudentPage = new AddStudentPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/studentmanagement/createstudent");

        addStudentPage.verifiedSuccessCreateStudent(
                "Nguyen Thu Ngoc",
                "2000-January-01",
                "thungoc@gmail.com",
                "01234",
                "123 Nguyen Van Cu"
        );
    }
    // Test case 6: Verify that the user can cancel adding a student
    @Test
    public void handleCancelCreateStudent() {
        loginPage = new LoginPage(driver);
        addStudentPage = new AddStudentPage(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/studentmanagement/createstudent");

        addStudentPage.verifyCancelCreateStudent();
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
