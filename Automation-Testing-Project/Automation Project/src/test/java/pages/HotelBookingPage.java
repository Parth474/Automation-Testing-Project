package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HotelBookingPage {
    WebDriver driver;
    WebDriverWait wait;

    By firstNameField = By.id("firstName");
    By lastNameField = By.id("lastName");
    By emailField = By.id("email");
    By phoneField = By.id("phone");
    By guestsField = By.id("guest");
    By checkInField = By.id("checkIn");
    By checkOutField = By.id("checkOut");
    By guestRatingDropdown = By.id("rating");
    By locationDropdown = By.name("location");
    By messageField = By.id("message");
    By submitButton = By.id("submit");
    By outputDiv = By.id("output"); 
    By nameError = By.id("nameError");

    public HotelBookingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterFirstName(String fname) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        el.clear();
        el.sendKeys(fname);
    }

    public void enterLastName(String lname) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField));
        el.clear();
        el.sendKeys(lname);
    }

    public void enterEmail(String email) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        el.clear();
        el.sendKeys(email);
    }

    public void enterPhone(String phone) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneField));
        el.clear();
        el.sendKeys(phone);
    }

    public void enterGuests(String guests) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(guestsField));
        el.clear();
        el.sendKeys(guests);
    }

    public void enterCheckIn(String checkIn) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(checkInField));
        el.clear();
        el.sendKeys(checkIn);
    }

    public void enterCheckOut(String checkOut) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(checkOutField));
        el.clear();
        el.sendKeys(checkOut);
    }

    public void enterMessage(String message) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(messageField));
        el.clear();
        el.sendKeys(message);
    }

    public void selectGuestRating(String rating) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(guestRatingDropdown));
        new Select(dropdown).selectByVisibleText(rating);
    }

    public void selectLocation(String location) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(locationDropdown));
        new Select(dropdown).selectByVisibleText(location);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }
    
    public boolean isOutputDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(outputDiv)).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

  
    public boolean isErrorMessageDisplayed() {
        try {
            List<WebElement> errors = driver.findElements(By.cssSelector(".error, .validation"));
            for (WebElement e : errors) {
                if (e.isDisplayed()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
    public String getNameErrorMessage() {
        try {
            WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(nameError));
            return errorElement.getText().trim();
        } catch (TimeoutException | NoSuchElementException e) {
            return null;
        }
    }
   
    public String getErrorMessageById(String errorId) {
        try {
            WebElement errorElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id(errorId))
            );
            return errorElement.getText().trim();
        } catch (TimeoutException | NoSuchElementException e) {
            return null;
        }
    }
}
