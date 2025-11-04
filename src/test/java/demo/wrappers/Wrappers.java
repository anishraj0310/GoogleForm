package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;


public class Wrappers {
    ChromeDriver driver;
    WebDriverWait wait;

    public Wrappers(ChromeDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /*
     * Write your selenium wrappers here
     */

     public void clickButton(String xpath) {
        By buttonLocator = By.xpath(xpath);

            // Wait until the button is clickable
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(buttonLocator));

            // Click the button
            button.click();

            System.out.println("Successfully clicked the button: " + xpath);
    }

    //Action for entering text in a text field
     public void enterText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click(); // Click first to make sure it's active
        element.clear(); // Clear any existing text
        element.sendKeys(text);
    }

    //Action for navigating to a provided URL
    public void navigateTo(String url) {
        driver.get(url);
    }

    //Action for checking if element is visible or not
    public boolean isElementVisible(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    //Action for checking if Text is visible or not
    public boolean isTextVisible(String text) {
        try {
            // Wait until any element containing the text is visible
            By textLocator = By.xpath("//*[contains(text(),'" + text + "')]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(textLocator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickRadioButton(By locator) {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.click();
    }


                //  //div[@role='checkbox' and @aria-label='Java']
                // //div[@role='checkbox' and @aria-label='Selenium']
                // //div[@role='checkbox' and @aria-label='TestNG']

    public void selectCheckBoxOptions(String... options) {
        for (String option : options) {
                By checkboxLocator = By.xpath("//div[@role='checkbox' and @aria-label='" + option + "']");

                WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(checkboxLocator));

                String ariaChecked = checkbox.getAttribute("aria-checked");
                if (ariaChecked == null || ariaChecked.equals("false")) {
                    checkbox.click();
                    System.out.println("Selected checkbox: " + option);
                } else {
                    System.out.println("Already selected: " + option);
                }
            }
        }

        public void selectFromDropdown(String optionText) throws InterruptedException{
        By dropdownLocator = By.xpath("//div[@role='listbox']");
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));
        dropdown.click();
        System.out.println("Dropdown opened");
        Thread.sleep(1000);
        By optionLocator = By.xpath("//div[@role='option' and .//span[text()='" + optionText + "']]");
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
        option.click();
        System.out.println("Selected option: " + optionText);
}

public void enterDateMinusDays(int daysBack) throws InterruptedException {
    //Calculate the date (today - N days)
    LocalDate date = LocalDate.now().minusDays(daysBack);
    String formattedDate = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

    String day = String.format("%02d", date.getDayOfMonth());
    String month = String.format("%02d", date.getMonthValue());
    String year = String.valueOf(date.getYear());

    //Locate the date field directly
    By dateField = By.xpath("//input[@type='date']");
    WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(dateField));

    //Clear existing input
    dateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
    dateInput.sendKeys(Keys.DELETE);
    Thread.sleep(300);

    //Enter DD
    dateInput.sendKeys(day);
    Thread.sleep(300);

    //Enter MM
    dateInput.sendKeys(month);
    Thread.sleep(300);

    //Enter YYYY
    dateInput.sendKeys(year);
    Thread.sleep(500);

    // Click outside to trigger form validation
    dateInput.sendKeys(Keys.TAB);

    System.out.println("Entered date (minus " + daysBack + " days): " + formattedDate);
}
public void clickAndType(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();     // activate field
        element.clear();     // clear old value if any
        element.sendKeys(value);
    }
    public void enterCurrentTime() {
        // Get current local time
        LocalTime now = LocalTime.now();
        String hour = String.format("%02d", now.getHour());
        String minute = String.format("%02d", now.getMinute());

        // Locators for Google Form fields
        By hourField = By.xpath("(//input[@aria-label='Hour'])[1]");
        By minuteField = By.xpath("(//input[@aria-label='Minute'])[1]");

        // Click and type into each
        clickAndType(hourField, hour);
        clickAndType(minuteField, minute);

        System.out.println("Entered current time: " + hour + ":" + minute);
    }

    public void printSuccessMessage() {
    // Define XPath for the success message element
    By successMsgLocator = By.xpath("//div[@class='vHW8K']");

    // Wait until the success message is visible on the page
    WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(successMsgLocator));

    // Extract and print the message text
    String successMessage = successMsgElement.getText();
    System.out.println(successMessage);
}

}
