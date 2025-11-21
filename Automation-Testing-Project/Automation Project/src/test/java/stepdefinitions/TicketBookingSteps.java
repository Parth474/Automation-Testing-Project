package stepdefinitions;

import base.LibraryClass;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import pages.TicketBookingPage;
import java.time.Duration;
import org.testng.Assert;   // ✅ Import TestNG Assert

public class TicketBookingSteps extends LibraryClass {
    TicketBookingPage ticketPage;

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    @Given("I open ticket booking page")
    public void openTicketBookingPage() {
        driver.get("https://webapps.tekstac.com/TicketBooking/TicketBookingForm.html");
        ticketPage = new TicketBookingPage(driver);
    }

    @When("I leave name blank and fill other fields")
    public void leaveNameBlankAndFillOtherFields() {
        ticketPage.enterFrom("Pune");
        ticketPage.enterTo("Mumbai");
        ticketPage.enterBoarding("Pune Stop");
        ticketPage.enterDropping("Mumbai Stop");
        ticketPage.enterDate("27/07/2025");
        ticketPage.selectTime("10.00AM");
        ticketPage.selectBusType("AC Seater");
        ticketPage.enterPhone("9876543210");
        ticketPage.selectMale();
        ticketPage.selectCountry("India");
        ticketPage.enterAddress("Some address");
    }

    @When("I leave phone field blank")
    public void phoneFieldBlank() {
        ticketPage.enterFrom("Pune");
        ticketPage.enterTo("Mumbai");
        ticketPage.enterBoarding("Pune Stop");
        ticketPage.enterDropping("Mumbai Stop");
        ticketPage.enterDate("27/07/2025");
        ticketPage.selectTime("10.00AM");
        ticketPage.selectBusType("AC Seater");
        ticketPage.enterName("Arya");
        ticketPage.selectMale();
        ticketPage.selectCountry("India");
        ticketPage.enterAddress("Some address");
    }

    @When("I enter invalid date format")
    public void enterInvalidDateFormat() {
        ticketPage.enterFrom("Pune");
        ticketPage.enterTo("Mumbai");
        ticketPage.enterBoarding("Pune Stop");
        ticketPage.enterDropping("Mumbai Stop");
        ticketPage.enterDate("asdfgh"); // Invalid
        ticketPage.selectTime("10.00AM");
        ticketPage.selectBusType("AC Seater");
        ticketPage.enterName("Parth");
        ticketPage.enterPhone("9876543210");
        ticketPage.selectMale();
        ticketPage.selectCountry("India");
        ticketPage.enterAddress("Some address");
    }

    @When("I fill all mandatory and optional fields with valid data")
    public void fillAllMandatoryAndOptionalFields() {
        ticketPage.enterFrom("Pune");
        ticketPage.enterTo("Mumbai");
        ticketPage.enterBoarding("Pune Stop");
        ticketPage.enterDropping("Mumbai Stop");
        ticketPage.enterDate("27/07/2025");
        ticketPage.selectTime("6.00AM");
        ticketPage.selectBusType("Sleeper");
        ticketPage.enterName("Parth");
        ticketPage.enterPhone("9876533210");
        ticketPage.selectMale();
        ticketPage.selectCountry("India");
        ticketPage.enterAddress("ABC Road, Pune");
    }

    @And("I submit the ticket booking form")
    public void submitTicketBookingForm() {
        ticketPage.clickSubmit();
    }

    @Then("I should see name field error")
    public void shouldSeeNameFieldError() {
        Assert.assertTrue(ticketPage.isErrorDisplayed("nameError"),
                "Expected name error was not displayed!");
    }

    @Then("I should see date field error")
    public void shouldSeeDateFieldError() {
        Assert.assertTrue(ticketPage.isErrorDisplayed("dateError"),
                "Expected date error was not displayed!");
    }

    @Then("I should see phone number error")
    public void phoneErrorMessage() {
        Assert.assertTrue(ticketPage.isErrorDisplayed("phoneError"),
                "Expected phone number error was not displayed!");
    }

    @Then("I should see booking confirmation")
    public void shouldSeeBookingConfirmation() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement output = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("output1")));
            scrollToElement(output);

            Assert.assertTrue(output.isDisplayed(), "Booking confirmation not displayed!");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Booking confirmation not displayed due to exception!");
        }
    }
}
