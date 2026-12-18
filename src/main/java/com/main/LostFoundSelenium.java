package com.main;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LostFoundSelenium {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String baseUrl = "https://collegelostfound1.netlify.app/";

    public void pause() throws InterruptedException {
        Thread.sleep(2000);
    }

    public void openBrowser() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(baseUrl);
        pause();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void goToPublicPageFromHome() throws InterruptedException {
        WebElement reportBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Report a Lost Item']")));
        reportBtn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("reportForm")));
        pause();
    }

    public boolean isReportFormVisible() {
        return driver.findElement(By.id("reportForm")).isDisplayed();
    }

    public void fillReportForm(String name, String color, String description,
                               String location, String ownerName, String ownerContact) throws InterruptedException {
        driver.findElement(By.id("itemName")).clear();
        driver.findElement(By.id("itemName")).sendKeys(name);
        driver.findElement(By.id("itemColor")).clear();
        driver.findElement(By.id("itemColor")).sendKeys(color);
        driver.findElement(By.id("itemDescription")).clear();
        driver.findElement(By.id("itemDescription")).sendKeys(description);
        driver.findElement(By.id("itemLocation")).clear();
        driver.findElement(By.id("itemLocation")).sendKeys(location);
        driver.findElement(By.id("ownerName")).clear();
        driver.findElement(By.id("ownerName")).sendKeys(ownerName);
        driver.findElement(By.id("ownerContact")).clear();
        driver.findElement(By.id("ownerContact")).sendKeys(ownerContact);

        WebElement terms = driver.findElement(By.id("termsCheck"));
        if (!terms.isSelected()) {
            terms.click();
        }
        pause();
    }

    public void submitReportForm() throws InterruptedException {
        driver.findElement(By.id("reportButton")).click();
        pause();
    }

    public void updateOwnerContactAndSubmit(String contact) throws InterruptedException {
        WebElement contactInput = driver.findElement(By.id("ownerContact"));
        contactInput.clear();
        contactInput.sendKeys(contact);
        pause();
        driver.findElement(By.id("reportButton")).click();
        pause();
    }

    public String getReportMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("reportMessage"))).getText();
    }

    public String getLostItemsText() {
        return driver.findElement(By.id("lostItems")).getText();
    }

    public void goToStaffPage() throws InterruptedException {
        driver.findElement(By.xpath("//button[@data-page='staff']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginForm")));
        pause();
    }

    public void staffLogin(String username, String password) throws InterruptedException {
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);
        pause();
        driver.findElement(By.id("loginButton")).click();
        pause();
    }

    public String getLoginMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginMessage"))).getText();
    }

    public boolean isStaffDashboardVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("staffDashboard"))).isDisplayed();
    }

    public void clickMarkAsFound() throws InterruptedException {
        WebElement markFoundBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#staffItems .mark-found")));
        markFoundBtn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#staffItems .finder-form")));
        pause();
    }

    public boolean isInlineFinderFormVisible() {
        return driver.findElement(By.cssSelector("#staffItems .finder-form")).isDisplayed();
    }

    public String submitFinderDetails(String finderName, String finderContact) throws InterruptedException {
        WebElement finderForm = driver.findElement(By.cssSelector("#staffItems .finder-form"));
        finderForm.findElement(By.name("finderName")).clear();
        finderForm.findElement(By.name("finderName")).sendKeys(finderName);
        finderForm.findElement(By.name("finderContact")).clear();
        finderForm.findElement(By.name("finderContact")).sendKeys(finderContact);
        pause();
        finderForm.findElement(By.cssSelector("button[type='submit']")).click();
        pause();

        List<WebElement> msgList = driver.findElements(By.cssSelector("#staffItems .finder-form .finder-msg"));
        return msgList.isEmpty() ? "" : msgList.get(0).getText();
    }

    public String getStaffMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("staffMessage"))).getText();
    }

    public void openStaffTab(String filter) throws InterruptedException {
        driver.findElement(By.cssSelector(".tab[data-filter='" + filter + "']")).click();
        pause();
    }

    public int getDeleteButtonCount() {
        List<WebElement> deleteButtons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.cssSelector("#staffItems .delete-item")));
        return deleteButtons.size();
    }

    public void deleteFirstItem() throws InterruptedException {
        List<WebElement> deleteButtons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.cssSelector("#staffItems .delete-item")));
        deleteButtons.get(0).click();
        Alert confirmAlert = wait.until(ExpectedConditions.alertIsPresent());
        pause();
        confirmAlert.accept();
        pause();
    }

    public void logoutStaff() throws InterruptedException {
        driver.findElement(By.id("logoutButton")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("homePage")));
        pause();
    }

    public boolean isHomePageActive() {
        return driver.findElement(By.id("homePage")).getAttribute("class").contains("active");
    }

    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}