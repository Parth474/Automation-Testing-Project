package stepdefinitions;

import java.util.List;

import org.testng.Assert;

import base.LibraryClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HotelBookingPage;

public class HotelBookingSteps extends LibraryClass {

    HotelBookingPage bookingPage;

    @Given("I open hotel booking page")
    public void i_open_hotel_booking_page() {
        driver.get("https://webapps.tekstac.com/TicketBooking/HotelBooking.html");
        bookingPage = new HotelBookingPage(driver);
    }

    @When("I leave first and last name blank and fill other fields")
    public void i_leave_name_blank() {
        bookingPage.enterEmail("test@example.com");
        bookingPage.enterPhone("9876543210");
        bookingPage.enterGuests("2");
        bookingPage.enterCheckIn("01/08/2025");
        bookingPage.enterCheckOut("05/08/2025");
        bookingPage.selectGuestRating("Good");
        bookingPage.selectLocation("Gateway");
    }

    @When("I enter left blank email format")
    public void i_enter_invalid_email() {
        bookingPage.enterFirstName("John");
        bookingPage.enterLastName("Doe");
        bookingPage.enterPhone("9876543210");
        bookingPage.enterGuests("2");
        bookingPage.enterCheckIn("01/08/2025");
        bookingPage.enterCheckOut("05/08/2025");
        bookingPage.selectGuestRating("Good");
        bookingPage.selectLocation("Gateway");
    }

    @When("I enter guests count as zero")
    public void i_enter_guests_zero() {
        bookingPage.enterFirstName("John");
        bookingPage.enterLastName("Doe");
        bookingPage.enterEmail("test@example.com");
        bookingPage.enterPhone("9876543210");
        bookingPage.enterGuests("0");
        bookingPage.enterCheckIn("01/08/2025");
        bookingPage.enterCheckOut("05/08/2025");
        bookingPage.selectGuestRating("Good");
        bookingPage.selectLocation("Gateway");
    }

    @When("I enter valid booking details")
    public void i_enter_valid_booking_details() {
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
    }

    @And("I submit the hotel booking form")
    public void i_submit_the_form() {
        bookingPage.clickSubmit();
    }

    @Then("I should see error message displayed")
    public void i_should_see_error_message() {
        String nameError = bookingPage.getErrorMessageById("nameError");
        String emailError = bookingPage.getErrorMessageById("emailError");

        if (nameError != null) {
            System.out.println("Error message displayed: " + nameError);
            Assert.assertTrue(true, "Name error is displayed correctly.");
        } else if (emailError != null) {
            System.out.println("Error message displayed: " + emailError);
            Assert.assertTrue(true, "Email error is displayed correctly.");
        } else {
            System.out.println("Error expected but not displayed!");
            Assert.fail("Error expected but not displayed!");
        }
    }

    @Then("I should see the booking confirmation")
    public void i_should_see_booking_confirmation() {
        Assert.assertTrue(bookingPage.isOutputDisplayed());
    }
}
