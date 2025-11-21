package tests;

import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.TicketBookingPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

import static org.testng.Assert.assertTrue;

public class TicketBookingTest {
    WebDriver driver;
    TicketBookingPage ticketPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/TicketBooking/TicketBookingForm.html");
        ticketPage = new TicketBookingPage(driver);
    }

    // TB-01-TC01 Validate Name Field is Mandatory
    @Test(priority = 1)
    public void testNameFieldIsMandatory() {
        ticketPage.enterFrom("Pune");
        ticketPage.enterTo("Mumbai");
        ticketPage.enterBoarding("Pune Stop");
        ticketPage.enterDropping("Mumbai Stop");
        ticketPage.enterDate("27/07/2025");
        ticketPage.selectTime("10.00AM");
        ticketPage.selectBusType("AC Seater");
        // skip name intentionally
        ticketPage.enterPhone("9876543210");
        ticketPage.selectMale();
        ticketPage.selectCountry("India");
        ticketPage.enterAddress("Some address");

        ticketPage.clickSubmit();
        assertTrue(isErrorMessageDisplayed(), "Expected error message not displayed for blank name!");
    }

    // TB-01-TC03 Verify form shows all errors when nothing is filled
    @Test(priority = 2)
    public void testAllFieldsEmptyShowsAllErrors() {
        ticketPage.clickSubmit();
        List<WebElement> errors = driver.findElements(By.cssSelector(".validation, .error"));
        assertTrue(errors.size() >= 4, "Expected multiple mandatory field errors!");
    }

    // TB-02-TC06 Date Field Rejects Invalid Format
    @Test(priority = 3)
    public void testInvalidDateFormat() {
        ticketPage.enterFrom("Pune");
        ticketPage.enterTo("Mumbai");
        ticketPage.enterBoarding("Pune Stop");
        ticketPage.enterDropping("Mumbai Stop");
        ticketPage.enterDate("asdfgh"); // invalid format
        ticketPage.selectTime("10.00AM");
        ticketPage.selectBusType("AC Seater");
        ticketPage.enterName("Jayesh");
        ticketPage.enterPhone("9876543210");
        ticketPage.selectMale();
        ticketPage.selectCountry("India");
        ticketPage.enterAddress("Some address");

        ticketPage.clickSubmit();
        assertTrue(isErrorMessageDisplayed(), "Expected error message not displayed for invalid date!");
    }

    // TB-06-TC13 Fill all mandatory and optional fields with valid data
    @Test(priority = 4)
    public void testFillAllMandatoryAndOptionalFields() {
        ticketPage.enterFrom("Pune");
        ticketPage.enterTo("Mumbai");
        ticketPage.enterBoarding("Pune Stop");
        ticketPage.enterDropping("Mumbai Stop");
        ticketPage.enterDate("27/07/2025");
        ticketPage.selectTime("6.00AM");
        ticketPage.selectBusType("Sleeper");
        ticketPage.enterName("Jayesh");
        ticketPage.enterPhone("9876543210");
        ticketPage.selectMale();
        ticketPage.selectCountry("India");
        ticketPage.enterAddress("ABC Road, Pune");

        ticketPage.clickSubmit();
        assertTrue(isBookingConfirmationDisplayed(), "Booking confirmation was not displayed!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    // helper to check if any error is shown
    private boolean isErrorMessageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            List<WebElement> errors = wait.until(d -> {
                List<WebElement> found = d.findElements(By.cssSelector(".validation, .error"));
                return !found.isEmpty() ? found : null;
            });
            return errors.stream().anyMatch(WebElement::isDisplayed);
        } catch (Exception ignored) {}
        return false;
    }

    // helper to check booking confirmation
    private boolean isBookingConfirmationDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement output = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("output1")));
            ((ChromeDriver) driver).executeScript("arguments[0].scrollIntoView(true);", output);
            return output.isDisplayed();
        } catch (Exception ignored) {}
        return false;
    }
}
