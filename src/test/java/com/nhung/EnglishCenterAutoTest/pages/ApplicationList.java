package com.nhung.EnglishCenterAutoTest.pages;

import nhunAutomation.utils.LogUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.List;

public class ApplicationList {
    private WebDriver driver;
    private WebDriverWait wait;

    private By reverseStatusBtn = By.className("reverse-status-btn");
    private By searchBox = By.id("search-bar");
    private By searchBtn = By.className("search-btn");
    private By approvedBtn;
    private By rejectedBtn;
    private By statusBox;
    private By rowCheckbox;
    private By status;

    public ApplicationList(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
    }

    public String getStatus(String className) {
        LogUtils.info("Getting status with class name: " + className);
        this.status = By.className(className);
        return driver.findElement(status).getText();
    }

    private void setSearchText(String searchText) {
        LogUtils.info("Setting search text: " + searchText);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
            WebElement searchBar = driver.findElement(searchBox);
            searchBar.clear();
            searchBar.sendKeys(searchText);
            LogUtils.info("Search text set successfully.");
        } catch (AssertionError e) {
            LogUtils.error("Set search text failed: " + e.getMessage());
            throw e;
        }
    }

    private void clickSearchButton() {
        LogUtils.info("Clicking search button with class name: search-btn");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
            driver.findElement(searchBtn).click();
            LogUtils.info("Click search button thành công.");
        } catch (AssertionError e) {
            LogUtils.error("Click search button thất bại: " + e.getMessage());
            throw e;
        }
    }

//    private void getApprovedBtn(String xPath) {
//        wait.until(ExpectedConditions.visibilityOfElementLocated(approvedBtn));
//        this.approvedBtn = By.xpath(xPath);
//    }

    private void clickApprovedBtn(String xPath) {
        LogUtils.info("Clicking approved button with XPath: " + xPath);
        try {
            this.approvedBtn = By.xpath(xPath);
            wait.until(ExpectedConditions.visibilityOfElementLocated(approvedBtn));
            driver.findElement(approvedBtn).click();
            LogUtils.info("Approved button click thành công");
        }catch (AssertionError e) {
            LogUtils.error("Click thất bại: " + e.getMessage());
            throw e;
        }
    }

    private void clickRejectedBtn(String xPath) {
        LogUtils.info("Clicking rejected button với XPath: " + xPath);
        try{
            this.rejectedBtn = By.xpath(xPath);
            wait.until(ExpectedConditions.visibilityOfElementLocated(rejectedBtn));
            driver.findElement(rejectedBtn).click();
            LogUtils.info("Rejected button click thành công.");
        } catch (AssertionError e) {
            LogUtils.error("Click thất bại: " + e.getMessage());
            throw e;
        }
    }

    private boolean getReverseStatusDisable() {
        LogUtils.info("Kiểm tra reverse status button có đươc kích hoạt hay không");
        wait.until(ExpectedConditions.visibilityOfElementLocated(reverseStatusBtn));
        this.driver.findElement(reverseStatusBtn);
//        System.out.println("isDisabled: " + driver.findElement(reverseStatusBtn).getAttribute("disabled"));
        String isDisabled = driver.findElement(reverseStatusBtn).getAttribute("disabled");
        if (isDisabled == null) {
            isDisabled = "false";
        } else {
            isDisabled = "true";
        }
        return !Boolean.parseBoolean(isDisabled);
    }

    private void clickReverseStatusBtn() {
        LogUtils.info("Click reverse status button với status: reverse-status-btn");
        wait.until(ExpectedConditions.elementToBeClickable(reverseStatusBtn));
        driver.findElement(reverseStatusBtn).click();
    }

    private void clickRowCheckbox(String[] xPath) {
        LogUtils.info("Clicking row checkboxes với XPath: " + String.join(", ", xPath));
        try {
            for(int i = 0; i < Array.getLength(xPath); i++) {
                this.rowCheckbox = By.xpath(xPath[i]);
                driver.findElement(rowCheckbox).click();
            }
            LogUtils.info("Row checkboxes click thành công");
        }catch (AssertionError e) {
            LogUtils.error("Click row checkboxes thất bại: " + e.getMessage());
            throw e;
        }
    }

    private String getStatusBox(String className) {
        LogUtils.info("Lấy status box " + className);
        this.statusBox = By.className(className);
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusBox));
        LogUtils.info("Status box text: " + driver.findElement(statusBox).getText());
        return driver.findElement(statusBox).getText();
    }

    private void pressEnter() {
        WebElement searchBar = driver.findElement(searchBox);
        searchBar.sendKeys(Keys.ENTER);
        LogUtils.info("Press Enter");
    }

    public void verifyReverseStatusBtn(String[] xPath) {
        LogUtils.info("Verifying reverse status button for checkboxes with XPath: " + String.join(", ", xPath));
        clickRowCheckbox(xPath);
        if(Array.getLength(xPath) == 1) {
            Assert.assertEquals(getReverseStatusDisable(), true);
            LogUtils.info("Reverse status button enabled");
        }else{
            Assert.assertEquals(getReverseStatusDisable(), false);
            LogUtils.info("Reverse status button disabled");
        }
    }

    public void ApproveApplication(String xPath) {
        clickApprovedBtn(xPath);
    }

    public void RejectApplication(String xPath) {
        clickRejectedBtn(xPath);
    }

    public void verifyApprovedApplication(String buttonXPath, String statusClassName, String status) {
        LogUtils.info("Verifying approved application");
        SoftAssert softAssert = new SoftAssert();
        try {
            ApproveApplication(buttonXPath);
            this.rejectedBtn = By.xpath(buttonXPath);
            String approvedBtnDisplay = driver.findElement(this.rejectedBtn).getCssValue("display");
            softAssert.assertEquals(approvedBtnDisplay, "none");
            softAssert.assertEquals(getStatusBox(statusClassName), "Approved");
            Assert.assertEquals(getStatus(status), "Approved");
            LogUtils.info("Test case passed: Approved application verified successfully.");
        } catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    public void verifyRejectApplication(String buttonXPath, String statusClassName, String status) {
        LogUtils.info("Verifying rejected application");
        SoftAssert softAssert = new SoftAssert();
        try {
            RejectApplication(buttonXPath);
            this.approvedBtn = By.xpath(buttonXPath);
            String rejectedBtnDisplay = driver.findElement(this.approvedBtn).getCssValue("display");
            softAssert.assertEquals(rejectedBtnDisplay, "none");
            softAssert.assertEquals(getStatusBox(statusClassName), "Rejected");
            Assert.assertEquals(getStatus(status), "Rejected");
            LogUtils.info("Test case passed: Rejected application verified successfully.");
        } catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    public void verifyReverseStatusBtnClick(String checkboxXPath, String statusClassName) {
        LogUtils.info("Verifying reverse status button click for checkbox");
        String[] checkboxCssSelectorArr = new String[1];
        checkboxCssSelectorArr[0] = checkboxXPath;

        try {
            verifyReverseStatusBtn(checkboxCssSelectorArr);

            String status = getStatusBox(statusClassName);
            clickReverseStatusBtn();
            String isDisabled = driver.findElement(reverseStatusBtn).getAttribute("disabled");
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                e.printStackTrace(); // Handle the exception (e.g., log it)
            }
            if (status.equals("Approved")) {
                Assert.assertEquals(getStatusBox(statusClassName), "Rejected");
            } else if (status.equals("Rejected")) {
                Assert.assertEquals(getStatusBox(statusClassName), "Approved");
            }
            LogUtils.info("Test case passed: Reverse status button click verified successfully.");
        } catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    public void verifiedSearchButtonHasValue(String dataGridXPath, String searchValue) {
        LogUtils.info("Verifying search button with value: " + searchValue);
        SoftAssert softAssert = new SoftAssert();
        try {
            setSearchText(searchValue);
            clickSearchButton();
            List<WebElement> rows = driver.findElements(By.className("MuiDataGrid-row"));
            Assert.assertTrue(rows.size() > 0, "No rows found after search with value: " + searchValue);
            LogUtils.info("Has value: " + searchValue);
            LogUtils.info("Test case passed");
        } catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    public void verifiedSearchButtonHasNoValue(String dataGridXPath, String searchValue) {
        LogUtils.info("Verifying search button with no value: " + searchValue);
        SoftAssert softAssert = new SoftAssert();
        try {
            setSearchText(searchValue);
            clickSearchButton();
            List<WebElement> rows = driver.findElements(By.className("MuiDataGrid-row"));
            Assert.assertTrue(rows.size() == 0, "Rows found after search with no value: " + searchValue);
            LogUtils.info("No value: " + searchValue);
            LogUtils.info("Test case passed");
        } catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    public void verifiedSearchButtonHasValuePressEnter(String dataGridXPath, String searchValue) {
        LogUtils.info("Verifying search button with value: " + searchValue);
        SoftAssert softAssert = new SoftAssert();
        try {
            setSearchText(searchValue);
            pressEnter();
            List<WebElement> rows = driver.findElements(By.className("MuiDataGrid-row"));
            Assert.assertTrue(rows.size() > 0, "No rows found after search with value: " + searchValue);
            LogUtils.info("Has value: " + searchValue);
            LogUtils.info("Test case passed");
        } catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }

    public void verifiedSearchButtonHasNoValuePressEnter(String dataGridXPath, String searchValue) {
        LogUtils.info("Verifying search button with no value: " + searchValue);
        SoftAssert softAssert = new SoftAssert();
        try {
            setSearchText(searchValue);
            pressEnter();
            List<WebElement> rows = driver.findElements(By.className("MuiDataGrid-row"));
            Assert.assertTrue(rows.size() == 0, "Rows found after search with no value: " + searchValue);
            LogUtils.info("No value: " + searchValue);
            LogUtils.info("Test case passed");
        } catch (AssertionError e) {
            LogUtils.error("Test case failed: " + e.getMessage());
            throw e;
        }
    }
}
