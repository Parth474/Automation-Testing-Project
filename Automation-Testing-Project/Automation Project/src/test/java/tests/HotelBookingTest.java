package tests;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.HotelBookingPage;	

public class HotelBookingTest {

    WebDriver driver;
    HotelBookingPage bookingPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/TicketBooking/HotelBooking.html");
        bookingPage = new HotelBookingPage(driver);
    }

    @Test(priority = 1)
    public void testFullNameMandatory() {
        bookingPage.enterEmail("test@example.com");
        bookingPage.enterPhone("9876543210");
        bookingPage.enterGuests("2");
        bookingPage.enterCheckIn("01/08/2025");
        bookingPage.enterCheckOut("05/08/2025");
        bookingPage.selectGuestRating("Good");
        bookingPage.selectLocation("Gateway");
        bookingPage.clickSubmit();
        Assert.assertTrue(bookingPage.isErrorMessageDisplayed());
    }

    @Test(priority = 2)
    public void testInvalidEmailFormat() {
        bookingPage.enterFirstName("John");
        bookingPage.enterLastName("Doe");
        bookingPage.enterEmail("invalidemail");
        bookingPage.enterPhone("9876543210");
        bookingPage.enterGuests("2");
        bookingPage.enterCheckIn("01/08/2025");
        bookingPage.enterCheckOut("05/08/2025");
        bookingPage.selectGuestRating("Good");
        bookingPage.selectLocation("Gateway");
        bookingPage.clickSubmit();
        Assert.assertTrue(bookingPage.isErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void testGuestsCountZero() {
        bookingPage.enterFirstName("John");
        bookingPage.enterLastName("Doe");
        bookingPage.enterEmail("test@example.com");
        bookingPage.enterPhone("9876543210");
        bookingPage.enterGuests("0");
        bookingPage.enterCheckIn("01/08/2025");
        bookingPage.enterCheckOut("05/08/2025");
        bookingPage.selectGuestRating("Good");
        bookingPage.selectLocation("Gateway");
        bookingPage.clickSubmit();
        Assert.assertTrue(bookingPage.isErrorMessageDisplayed());
    }

    @Test(priority = 4)
    public void testSuccessfulBooking() {
        bookingPage.enterFirstName("John");
        bookingPage.enterLastName("Doe");
        bookingPage.enterEmail("test@example.com");
        bookingPage.enterPhone("9876543210");
        bookingPage.enterGuests("2");
        bookingPage.enterCheckIn("01/08/2025");
        bookingPage.enterCheckOut("05/08/2025");
        bookingPage.selectGuestRating("Good");
        bookingPage.selectLocation("Gateway");
        bookingPage.enterMessage("Looking forward to my stay!");
        bookingPage.clickSubmit();
        Assert.assertTrue(bookingPage.isOutputDisplayed());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
