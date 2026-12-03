package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {

    ChromeDriver driver;
    WebDriverWait wait;

    public Wrappers(ChromeDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Wait for an element and click it
    public void clickElement(By locator) {
        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        );
        element.click();
    }

    // Enter text into a text field
    public void enterText(By locator, String value) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );
        element.clear();
        element.sendKeys(value);
    }

    // Enter text into a question's input field
    public void enterTextInQuestion(String value) {

        WebElement input = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@class='whsOnd zHQkBf']")
            )
        );
    
        input.sendKeys(value);
    }

    public void enterTextInQuestio(String value) {
        

        WebElement input = driver.findElement(
            By.xpath("//textarea[@class='KHxj8b tL9Q4c']")
        );

        input.sendKeys(value);
    }


    // Select a radio button or checkbox by its visible option
    public void selectChoice(){
        driver.findElement(
    By.xpath("(//div[@class='AB7Lab Id5V1'])[1]")
).click();
    }
        

        // Select a radio button or checkbox by its visible option
    public void selectChoic(){
        WebElement java = driver.findElement(
    By.xpath("//div[@role='checkbox' and @aria-label='Java']")
);
java.click();

WebElement selenium = driver.findElement(
    By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")
);
selenium.click();

WebElement testng = driver.findElement(
    By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")
);
testng.click();
    }
    

    // Select an option from a Google Forms dropdown
    // public void selectDropdownOption() {
       

    //     WebElement dropdown = driver.findElement(
    //         By.xpath("(//div[@class='e2CuFe eU809d'])[1]")
    //     );

    //     dropdown.click();

    //     WebElement optionLocator = driver.findElement(
    //         By.xpath(
    //         "(//span[text()='Mr'])[1]"
    //     ));

    //     optionLocator.click();
    // }
    public void selectDropdownOption() {

        // Step 1: Open the dropdown
        WebElement dropdown = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[@class='e2CuFe eU809d'])[1]")
            )
        );
    
        dropdown.click();
    
        // Step 2: Wait for the Mr option to become visible
        WebElement option = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='option']//span[normalize-space()='Mr']")
            )
        );
    
        // Step 3: Click the Mr option
        option.click();
    
        System.out.println("Dropdown option selected: Mr");
    }
    public void selectdate(String formattedDate){
        // Locate the date field
WebElement dateField = driver.findElement(
    By.xpath("//input[@type='date']")
);

// Enter the calculated date
dateField.sendKeys(formattedDate);
    }

    // Read text from an element
    public String getText(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    public void clickButton() {

        WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Submit']/ancestor::div[@role='button']")
            )
        );
    
        submitButton.click();
    
        WebElement finalMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='vHW8K']")
            )
        );
    
        System.out.println("Confirmation Message: " + finalMessage.getText());
        // Step 3: Print confirmation message
    System.out.println("Confirmation Message: " + finalMessage.getText());
    }

    

    

    // Wait until an element is visible
    public void waitForElement(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public void enterTime(String hour, String minute) {

        // Enter hour
        WebElement hourField = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@aria-label='Hour']")
            )
        );
        hourField.sendKeys(hour);
    
        // Enter minute
        WebElement minuteField = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@aria-label='Minute']")
            )
        );
        minuteField.sendKeys(minute);
        
    }
}
