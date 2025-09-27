package com.nhung.EnglishCenterAutoTest.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

public class AddClassPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By className = By.className("class-name");
    private By course = By.className("course");
    private By teacher = By.className("teacher");
    private By studentNumber = By.className("student-number");
    private By cancelBtn = By.className("cancel-button");
    private By saveBtn = By.className("save-button");
    private By classNameError = By.className("class-name-error");
    private By courseError = By.className("course-error");
    private By teacherError = By.className("teacher-error");
    private By nullStudentNumberError = By.className("null-student-number-error");
    private By validateStudentNumberError = By.className("validate-student-number-error");
    private By endDateError = By.className("end-date-error");

    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public AddClassPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
    }

    private void setClassName(String classname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(className));
        driver.findElement(className).sendKeys(classname);
    }

    private void setIntergerStudentNumber(Integer studentnumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(studentNumber));
        driver.findElement(studentNumber).sendKeys(studentnumber.toString());
    }

    private void setDoubleStudentNumber(Double studentnumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(studentNumber));
        driver.findElement(studentNumber).sendKeys(studentnumber.toString());
    }

    private void setCourse(String course) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(this.course));
        driver.findElement(this.course).click();
        WebElement courseOption = driver.findElement(By.xpath("//li[normalize-space()='"+ course +"']"));
        Assert.assertTrue(courseOption.isDisplayed(), "Course option is not displayed");
        courseOption.click();
    }

    private void setTeacher(String teacher) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(this.teacher));
        driver.findElement(this.teacher).click();
        WebElement teacherOption = driver.findElement(By.xpath("//li[normalize-space()='" + teacher +"']"));
        Assert.assertTrue(teacherOption.isDisplayed(), "Teacher option is not displayed");
        teacherOption.click();
    }

    private void setStartDate(String startDate) {
        Date nowDate = new Date();
        String[] date = startDate.split("-");
        driver.findElement(By.xpath("(//*[name()='svg'][@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium css-1umw9bq-MuiSvgIcon-root'])[1]")).click();

        driver.findElement(By.cssSelector("[role='presentation'] [class*='MuiPickersCalendarHeader-label']")).click();

        sleep(200);

        driver.findElement(By.xpath("//div[contains(@class,'MuiYearCalendar-root')]//button[text()='" + date[0] + "']")).click();

        sleep(200);

        By nextArrow = By.cssSelector("button[aria-label='Next month']");
        By monthYearLabel = By.cssSelector("[class*='MuiPickersCalendarHeader-label']");

        while (true) {
            String label = driver.findElement(monthYearLabel).getText();
            if (label.contains(date[1]) && label.contains(date[0])) {
                break;
            }
            driver.findElement(nextArrow).click();
        }
        sleep(200);
        driver.findElement(By.xpath("//button[@role='gridcell' and text()='" + String.valueOf(Integer.parseInt(date[2])) + "']")).click();
    }

    private void setEndDate(String endDate) {
        Date nowDate = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(nowDate);
        calendar.add(Calendar.DAY_OF_MONTH, 1);
        Date nextDay = calendar.getTime();
        String[] date = endDate.split("-");
        driver.findElement(By.xpath("(//*[name()='svg'][@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium css-1umw9bq-MuiSvgIcon-root'])[2]")).click();

        sleep(200);

        driver.findElement(By.cssSelector("[role='presentation'] [class*='MuiPickersCalendarHeader-label']")).click();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.findElement(By.xpath("//div[contains(@class,'MuiYearCalendar-root')]//button[text()='" + date[0] + "']")).click();

        sleep(200);

        By nextArrow = By.cssSelector("button[title='Next month']");
        By monthYearLabel = By.cssSelector("[class*='MuiPickersCalendarHeader-label']");

        while (true) {
            String label = driver.findElement(monthYearLabel).getText();
            if (label.contains(date[1]) && label.contains(date[0])) {
                break;
            }
            driver.findElement(nextArrow).click();
        }
        sleep(200);
        driver.findElement(By.xpath("//button[@role='gridcell' and text()='" + String.valueOf(Integer.parseInt(date[2])) + "']")).click();
    }

    private void getClassNameErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(classNameError));
        String classNameErrorCssValue = driver.findElement(classNameError).getCssValue("display");
        Assert.assertEquals(classNameErrorCssValue, "block");
    }

    private void getCourseErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(courseError));
        String courseErrorCssValue = driver.findElement(courseError).getCssValue("display");
        Assert.assertEquals(courseErrorCssValue, "block");
    }

    private void getTeacherErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(teacherError));
        String teacherErrorCssValue = driver.findElement(teacherError).getCssValue("display");
        Assert.assertEquals(teacherErrorCssValue, "block");
    }

    private void getNullStudentNumberErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nullStudentNumberError));
        String nullStudentNumberErrorCssValue = driver.findElement(nullStudentNumberError).getCssValue("display");
        Assert.assertEquals(nullStudentNumberErrorCssValue, "block");
    }

    private void getValidateStudentNumberErrorDisplay() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(validateStudentNumberError));
        String validateStudentNumberErrorCssValue = driver.findElement(validateStudentNumberError).getCssValue("display");
        Assert.assertEquals(validateStudentNumberErrorCssValue, "block");
    }

    private void getEndDateErrorDisplay(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(endDateError));
        String endDateErrorCssValue = driver.findElement(endDateError).getCssValue("display");
        Assert.assertEquals(endDateErrorCssValue, "block");
    }

    private void clickCancelBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelBtn));
        driver.findElement(cancelBtn).click();
    }

    private void clickSaveBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        driver.findElement(saveBtn).click();
    }

    public boolean isAlertPresent() {
        try {
            Alert alert = driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    public void verifyClickCancelBtn() {
        clickCancelBtn();
        Assert.assertFalse(driver.getCurrentUrl().contains("createclass"), "FAIL. Còn ở trang Class");
    }

    public void verifyClickSaveBtnWithAllNullField() {
        clickSaveBtn();
        getClassNameErrorDisplay();
        getCourseErrorDisplay();
        getTeacherErrorDisplay();
        getNullStudentNumberErrorDisplay();
    }

    public void verifyCreateClassSuccess(String className, String course, String teacher, Integer studentNumber, String startDate, String endDate) {
        setClassName(className);
        setCourse(course);
        setTeacher(teacher);
        setIntergerStudentNumber(studentNumber);
        setStartDate(startDate);
        setEndDate(endDate);
        clickSaveBtn();
        boolean isAlertPresent = isAlertPresent();
        if (isAlertPresent) {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            Assert.assertEquals(alertText, "Thêm lớp học thành công");
            alert.accept();
            Assert.assertFalse(driver.getCurrentUrl().contains("createclass"), "FAIL. Vẫn đang ở trang Create Class");
        }
    }

    public void VerifyClickSaveBtnWithStudentNumberLessThanZero() {
        setClassName("I651");
        setCourse("COMMUNICATION");
        setTeacher("Do Thi Thu Huong");
        setIntergerStudentNumber(-24);
        setStartDate("2025-May-24");
        setEndDate("2025-June-24");
        clickSaveBtn();
        getValidateStudentNumberErrorDisplay();
    }

    public void VerifyClickSaveBtnWithStudentNumberIsNonInterger() {
        setClassName("I651");
        setCourse("COMMUNICATION");
        setTeacher("Do Thi Thu Huong");
        setDoubleStudentNumber(1.3);
        setStartDate("2025-May-24");
        setEndDate("2025-June-24");
        clickSaveBtn();
        getValidateStudentNumberErrorDisplay();
    }

    public void verifySelectEndDateBeforeStartDate() {
        setStartDate("2026-June-24");
        setEndDate("2026-May-24");
        getEndDateErrorDisplay();
    }

}
