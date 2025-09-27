package com.nhung.EnglishCenterAutoTest.testcases;

import com.nhung.EnglishCenterAutoTest.pages.ApplicationList;
import com.nhung.EnglishCenterAutoTest.pages.LoginPage;
import com.nhung.commons.BaseTest;
import nhunAutomation.utils.LogUtils;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class ApplicationListTest extends BaseTest {
    ApplicationList applicationList;
    LoginPage loginPage;

    @Test
    public void handleApproved() {
        LogUtils.info("Chạy testcase handleApproved");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_250419213709/applicationlist");

        applicationList.verifyApprovedApplication(
                "(//button[normalize-space()='Approve'])[1]",
                "status-box",
                "status-column");
        LogUtils.info("Kết thúc testcase handleApproved" +
                "\n--------------------------------------------------");
    }

    @Test
    public void handleRejected() {
        LogUtils.info("Chạy testcase handleRejected");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_250419214033/applicationlist");

        applicationList.verifyRejectApplication(
                "(//button[normalize-space()='Reject'])[1]",
                "status-box",
                "status-column");
        LogUtils.info("Kết thúc testcase handleRejected" +
                "\n--------------------------------------------------");
    }

    @Test
    void handleReverseStatus1Checked() {
        LogUtils.info("Chạy testcase handleReverseStatus1Checked");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_20250331152048/applicationlist");

        applicationList.verifyReverseStatusBtn(new String[] {"(//input[@name='select_row'])[1]"});
        LogUtils.info("Kết thúc testcase handleReverseStatus1Checked" +
                "\n--------------------------------------------------");
    }

    @Test
    void handleReverseStatusMultiChecked() {
        LogUtils.info("Chạy testcase handleReverseStatusMultiChecked");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_20250331152048/applicationlist");

        applicationList.verifyReverseStatusBtn(new String[] {"(//input[@name='select_row'])[1]",
                "(//input[@name='select_row'])[2]"});
        LogUtils.info("Kết thúc testcase handleReverseStatusMultiChecked" +
                "\n--------------------------------------------------");
    }

    @Test
    void handleReverseStatusClick() {
        LogUtils.info("Chạy testcase handleReverseStatusClick");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_250419213709/applicationlist");

        applicationList.verifyReverseStatusBtnClick(
                "(//input[@name='select_row'])[1]",
                "status-column");
        LogUtils.info("Kết thúc testcase handleReverseStatusClick" +
                "\n--------------------------------------------------");
    }

    @Test
    void handleSearchHasValueClickSearchButton() {
        LogUtils.info("Chạy testcase handleSearchHasValue");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_250419213709/applicationlist");

        applicationList.verifiedSearchButtonHasValue(
                "//div[@class='MuiPaperGrid-root']",
                "Nguyen Van A"
                );
        LogUtils.info("Kết thúc testcase handleSearchHasValue" +
                "\n--------------------------------------------------");
    }

    @Test
    void handleSearchHasValuePressEnter() {
        LogUtils.info("Chạy testcase handleSearchHasValuePressEnter");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_250419213709/applicationlist");

        applicationList.verifiedSearchButtonHasValuePressEnter(
                "//div[@class='MuiPaperGrid-root']",
                "Nguyen Van A"
        );
        LogUtils.info("Kết thúc testcase handleSearchHasValue" +
                "\n--------------------------------------------------");
    }

    @Test
    void handleSearchHasNoValue() {
        LogUtils.info("Chạy testcase handleSearchHasNoValue");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_250419213709/applicationlist");

        applicationList.verifiedSearchButtonHasNoValue(
                "//div[@class='MuiPaperGrid-root']",
                "abcdef"
        );
        LogUtils.info("Kết thúc testcase handleSearchHasNoValue" +
                "\n--------------------------------------------------");
    }

    @Test
    void handleSearchHasNoValuePressEnter() {
        LogUtils.info("Chạy testcase handleSearchHasNoValuePressEnter");
        loginPage = new LoginPage(driver);
        applicationList = new ApplicationList(driver);

        loginPage.login("manager01", "a123456");
        loginPage.verifyLoginSuccess();

        driver.get("http://localhost:3000/admin/classmanagement/IELTS_1_250419213709/applicationlist");

        applicationList.verifiedSearchButtonHasNoValuePressEnter(
                "//div[@class='MuiPaperGrid-root']",
                "abcdef"
        );
        LogUtils.info("Kết thúc testcase handleSearchHasNoValue" +
                "\n--------------------------------------------------");
    }
}
