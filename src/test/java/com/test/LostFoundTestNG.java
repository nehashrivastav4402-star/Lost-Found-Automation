package com.test;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.main.LostFoundSelenium;

public class LostFoundTestNG {

    private LostFoundSelenium app;

    @BeforeClass
    public void setUp() throws InterruptedException {
        app = new LostFoundSelenium();
        app.openBrowser();
    }

    @Test(priority = 1)
    public void testHomePageAndNavigation() throws InterruptedException {
        Assert.assertTrue(app.getPageTitle().contains("College Lost & Found"), "Page title mismatch!");
        app.goToPublicPageFromHome();
        Assert.assertTrue(app.isReportFormVisible(), "Public report form should be visible.");
    }

    @Test(priority = 2)
    public void testInvalidMobileValidation() throws InterruptedException {
        app.fillReportForm("Blue Bottle", "Blue", "Steel bottle", "Canteen", "Rahul", "5123456789");
        app.submitReportForm();

        String msg = app.getReportMessage();
        Assert.assertTrue(msg.contains("must start with 6, 7, 8, or 9"),
                "Expected mobile validation error, got: " + msg);
    }

    @Test(priority = 3)
    public void testValidLostItemSubmission() throws InterruptedException {
        app.updateOwnerContactAndSubmit("9876543210");

        String msg = app.getReportMessage();
        Assert.assertTrue(msg.contains("Item reported successfully!"),
                "Expected success message, got: " + msg);
        Assert.assertTrue(app.getLostItemsText().contains("Blue Bottle"),
                "Newly reported item should appear in Lost Items list.");
    }

    @Test(priority = 4)
    public void testStaffLogin() throws InterruptedException {
        app.goToStaffPage();

        // Invalid login check
        app.staffLogin("wrong", "0000");
        Assert.assertTrue(app.getLoginMessage().contains("Invalid username or password"),
                "Expected invalid login error.");

        // Valid login check
        app.staffLogin("admin", "1234");
        Assert.assertTrue(app.isStaffDashboardVisible(),
                "Staff dashboard should be visible after valid login.");
    }

    @Test(priority = 5)
    public void testInlineFinderFormAndMarkFound() throws InterruptedException {
        app.clickMarkAsFound();
        Assert.assertTrue(app.isInlineFinderFormVisible(), "Inline finder form should open instead of popup.");

        // 1. Blank finder name check
        String blankErr = app.submitFinderDetails("   ", "9876543211");
        Assert.assertTrue(blankErr.contains("Finder name cannot be blank"),
                "Expected blank finder name error, got: " + blankErr);

        // 2. Invalid mobile starting with 4
        String phoneErr = app.submitFinderDetails("Amit Sharma", "4123456789");
        Assert.assertTrue(phoneErr.contains("must start with 6, 7, 8, or 9"),
                "Expected invalid mobile error, got: " + phoneErr);

        // 3. Valid finder details
        app.submitFinderDetails("Amit Sharma", "8765432109");
        Assert.assertTrue(app.getStaffMessage().contains("marked as FOUND"),
                "Expected item marked as FOUND message.");
    }

    @Test(priority = 6)
    public void testFoundTabAndDeleteButton() throws InterruptedException {
        app.openStaffTab("FOUND");
        Assert.assertTrue(app.getDeleteButtonCount() > 0, "Delete button should be visible on Found items.");

        app.deleteFirstItem();
        Assert.assertTrue(app.getStaffMessage().contains("deleted successfully"),
                "Expected delete confirmation message.");
    }

    @Test(priority = 7)
    public void testStaffLogout() throws InterruptedException {
        app.logoutStaff();
        Assert.assertTrue(app.isHomePageActive(), "User should return to Home page after logout.");
    }

    @AfterClass
    public void tearDown() {
        app.closeBrowser();
    }
}