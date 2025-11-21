package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TicketBookingPage {
    WebDriver driver;

    public TicketBookingPage(WebDriver driver) {
        this.driver = driver;
    }

    // Booking details
    By fromField = By.id("from");
    By toField = By.id("to");
    By boardingField = By.id("boarding");
    By droppingField = By.id("dropping");
    By dateField = By.id("date");
    By timeSelect = By.id("Time");
    By busTypeSelect = By.id("bus");

    // Personal details
    By nameField = By.id("name");
    By phoneField = By.id("phone");
    By maleRadio = By.id("male");
    By femaleRadio = By.id("female");
    By otherRadio = By.id("other");
    By countrySelect = By.id("country");
    By addressTextarea = By.id("address");

    By submitButton = By.id("submit");
    
    public void enterFrom(String value) 
    { 
    	driver.findElement(fromField).sendKeys(value); 
    }
    
    public void enterTo(String value) { 
    	driver.findElement(toField).sendKeys(value); 
    }
    
    public void enterBoarding(String value) { 
    	driver.findElement(boardingField).sendKeys(value); 
    }
    
    public void enterDropping(String value) { 
    	driver.findElement(droppingField).sendKeys(value); 
    }
    public void enterDate(String value) { 
    	driver.findElement(dateField).sendKeys(value); 
    }
    
    public void selectTime(String value) { 
    	driver.findElement(timeSelect).sendKeys(value); 
    }
    public void selectBusType(String value) { 
    	driver.findElement(busTypeSelect).sendKeys(value); 
    }
    public void enterName(String value) { driver.findElement(nameField).sendKeys(value); }
    public void enterPhone(String value) { driver.findElement(phoneField).sendKeys(value); }
    public void selectMale() { driver.findElement(maleRadio).click(); }
    public void selectFemale() { driver.findElement(femaleRadio).click(); }
    public void selectOther() { driver.findElement(otherRadio).click(); }
    public void selectCountry(String value) { driver.findElement(countrySelect).sendKeys(value); }
    public void enterAddress(String value) { driver.findElement(addressTextarea).sendKeys(value); }

    public void clickSubmit() { driver.findElement(submitButton).click(); }

    	
    public boolean isErrorDisplayed(String errorId) {
        try {
            WebElement errorElement = driver.findElement(By.id(errorId));
            return errorElement.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
