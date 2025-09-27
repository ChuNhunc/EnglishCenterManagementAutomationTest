package com.nhung.EnglishCenterAutoTest.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.lang.reflect.Array;
import java.time.Duration;

public class AddStudentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By FullNameField = By.className("full-name");
    private By EmailField = By.className("email");
    private By PhoneNumberField = By.className("phone-number");
    private By AddressField = By.className("address");
    private By CancelBtn = By.className("cancel-button");
    private By SaveBtn = By.className("save-button");
    private By FullNameError = By.className("fullname-error");
    private By EmailError = By.className("email-error");
    private By PhoneNumberError = By.className("phonenumber-error");
    private By NullEmailError = By.className("null-email-error");
    private By NullPhoneNumberError = By.className("null-phonenumber-error");

    public AddStudentPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
    }


    private void setFullNameField(String fullname) {
        Assert.assertEquals(driver.findElement(FullNameField).isDisplayed(), true);
        driver.findElement(FullNameField).sendKeys(fullname);
    }

    private void setDateOfBirthField(String dateValue) {
        String[] date = dateValue.split("-");
        driver.findElement(By.xpath("//button[@aria-label='Choose date']//*[name()='svg']")).click();

        driver.findElement(By.cssSelector("[role='presentation'] [class*='MuiPickersCalendarHeader-label']")).click();

        driver.findElement(By.xpath("//div[contains(@class,'MuiYearCalendar-root')]//button[text()='" + date[0] + "']")).click();

        By prevArrow = By.cssSelector("button[aria-label='Previous month']");
        By monthYearLabel = By.cssSelector("[class*='MuiPickersCalendarHeader-label']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        while (true) {
            String label = driver.findElement(monthYearLabel).getText();
            if (label.contains(date[1]) && label.contains(date[0])) {
                break;
            }
            driver.findElement(prevArrow).click();
        }
        driver.findElement(By.xpath("//button[@role='gridcell' and text()='" + String.valueOf(Integer.parseInt(date[2])) + "']")).click();
    }

    private void setEmailField(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(EmailField));
        driver.findElement(EmailField).sendKeys(email);
    }

    private void setPhoneNumberField(String phoneNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PhoneNumberField));
        driver.findElement(PhoneNumberField).sendKeys(phoneNumber);
    }

    private void setAddressField(String address) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(AddressField));
        driver.findElement(AddressField).sendKeys(address);
    }

    private void clickCancelBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(CancelBtn));
        driver.findElement(CancelBtn).click();
    }

    private void clickSaveBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(SaveBtn));
        driver.findElement(SaveBtn).click();
    }

    private String getFullNameErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(FullNameError));
        return driver.findElement(FullNameError).getCssValue("display");
    }

    private String getEmailErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(EmailError));
        return driver.findElement(EmailError).getCssValue("display");
    }

    private String getPhoneNumberErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PhoneNumberError));
        return driver.findElement(PhoneNumberError).getCssValue("display");
    }

    private String getNullEmailErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(NullEmailError));
        return driver.findElement(NullEmailError).getCssValue("display");
    }
    
    private String getNullPhoneNumberErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(NullPhoneNumberError));
        return driver.findElement(NullPhoneNumberError).getCssValue("display");
    }

    public void createStudent(String fullname, String dateValue, String email, String phoneNumber, String address) {
        setFullNameField(fullname);
        setDateOfBirthField(dateValue);
        setEmailField(email);
        setPhoneNumberField(phoneNumber);
        setAddressField(address);
        clickSaveBtn();
    }

    public void cancelCreateStudent() {
        clickCancelBtn();
    }

    public void createStudentWithNullFullName(String dateValue, String email, String phoneNumber, String address) {
        setFullNameField("");
        setDateOfBirthField(dateValue);
        setEmailField(email);
        setPhoneNumberField(phoneNumber);
        setAddressField(address);
        clickSaveBtn();
        Assert.assertEquals(getNullEmailErrorDisplay(), "block");
    }

    public void createStudentWithInvalidEmail(String fullname, String dateValue, String phoneNumber, String address) {
        setFullNameField(fullname);
        setDateOfBirthField(dateValue);
        setEmailField("abcd");
        setPhoneNumberField(phoneNumber);
        setAddressField(address);
        clickSaveBtn();
        Assert.assertEquals(getEmailErrorDisplay(), "block");
    }

    public void createStudentWithNullEmail(String fullname, String dateValue, String phoneNumber, String address) {
        setFullNameField(fullname);
        setDateOfBirthField(dateValue);
        setEmailField("");
        setPhoneNumberField(phoneNumber);
        setAddressField(address);
        clickSaveBtn();
        Assert.assertEquals(getEmailErrorDisplay(), "block");
    }

    public void createStudentWithInvalidPhoneNumber(String fullname, String dateValue, String email, String address, String phoneNumber) {
        setFullNameField(fullname);
        setDateOfBirthField(dateValue);
        setEmailField(email);
        setPhoneNumberField(phoneNumber);
        setAddressField(address);
        clickSaveBtn();
        Assert.assertEquals(getPhoneNumberErrorDisplay(), "block");
    }

    public void createStudentWithNullPhoneNumber(String fullname, String dateValue, String email, String address) {
        setFullNameField(fullname);
        setDateOfBirthField(dateValue);
        setEmailField(email);
        setAddressField(address);
        clickSaveBtn();
        Assert.assertEquals(getNullPhoneNumberErrorDisplay(), "block");
    }

    public boolean isAlertPresent() {
        try {
            Alert alert = driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    public void verifiedSuccessCreateStudent(String fullname, String dateValue, String email, String phoneNumber, String address) {
        setFullNameField(fullname);
        setDateOfBirthField(dateValue);
        setEmailField(email);
        setPhoneNumberField(phoneNumber);
        setAddressField(address);
        try {
            Thread.sleep(3000); // Sleep for 1 second
        } catch (InterruptedException e) {
            e.printStackTrace(); // Handle the exception (e.g., log it)
        }
        clickSaveBtn();
        boolean isAlertPresent = isAlertPresent();
        if (isAlertPresent) {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            Assert.assertEquals(alertText, "Thêm học sinh thành công");
            alert.accept();
            Assert.assertFalse(driver.getCurrentUrl().contains("createstudent"), "FAIL. Vẫn đang ở trang Create Student");
        }
    }

    public void verifyCancelCreateStudent() {
        cancelCreateStudent();
        Assert.assertFalse(driver.getCurrentUrl().contains("createstudent"), "FAIL. Vẫn đang ở trang Create Student");
    }
}

