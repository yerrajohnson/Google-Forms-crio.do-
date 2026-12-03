package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;



public class TestCases {

    ChromeDriver driver;
    Wrappers wrapper;

    
@BeforeTest
public void startBrowser() {
    System.setProperty(
    "webdriver.chrome.driver",
    System.getProperty("user.home") + "/.local/bin/chromedriver"
);

    System.setProperty(
        "java.util.logging.config.file",
        "logging.properties"
    );

    ChromeOptions options = new ChromeOptions();

    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--disable-gpu");
    // options.addArguments("--headless=new");
    options.addArguments("--window-size=1920,1080");
    options.addArguments("--remote-allow-origins=*");
    options.addArguments("--disable-dev-shm-usage");
options.addArguments("--no-sandbox");
options.addArguments("--disable-gpu");

    LoggingPreferences logs = new LoggingPreferences();

    logs.enable(LogType.BROWSER, Level.ALL);
    logs.enable(LogType.DRIVER, Level.ALL);

    options.setCapability("goog:loggingPrefs", logs);

    System.setProperty(
        ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
        "build/chromedriver.log"
    );

    // Selenium Manager automatically manages ChromeDriver
    driver = new ChromeDriver(options);

    driver.manage().window().maximize();

    wrapper = new Wrappers(driver);
}



    @Test
    public void testCase01() throws InterruptedException {

        // Open Google Form
        driver.get(
            "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform"
        );

        // 1. Enter learner name
        wrapper.enterTextInQuestion(
            "Crio Learner"
        );

        // 2. Enter automation practice reason with current epoch time
        long epochTime = Instant.now().getEpochSecond();

        String reason = "I want to be the best QA Engineer! " + epochTime;

        wrapper.enterTextInQuestio(
            reason
        );

        // 3. Select automation testing experience
        wrapper.selectChoice();

        // 4. Select Java, Selenium and TestNG
       

        wrapper.selectChoic();
        

        // 5. Select preferred way of addressing
        wrapper.selectDropdownOption();

        // 6. Calculate date 7 days before today
       // Calculate current date minus 7 days
LocalDate date = LocalDate.now().minusDays(7);

// Convert date into yyyy-MM-dd format
String formattedDate = date.format(DateTimeFormatter.ISO_LOCAL_DATE);
     wrapper.selectdate(formattedDate);
    

        // 7. Enter time as 07:30 AM
        wrapper.enterTime("07", "30");

        
    wrapper.clickButton();    

    }


    @AfterTest
    public void endTest() {

        if (driver != null) {
            driver.quit();
        }
    }
}
// public class TestCases {
//     ChromeDriver driver;

//     /*
//      * TODO: Write your tests here with testng @Test annotation. 
//      * Follow `testCase01` `testCase02`... format or what is provided in instructions
//      */

     
//     /*
//      * Do not change the provided methods unless necessary, they will help in automation and assessment
//      */
//     @BeforeTest
//     public void startBrowser()
//     {
//         System.setProperty("java.util.logging.config.file", "logging.properties");

//         // NOT NEEDED FOR SELENIUM MANAGER
//         // WebDriverManager.chromedriver().timeout(30).setup();

//         ChromeOptions options = new ChromeOptions();
//         LoggingPreferences logs = new LoggingPreferences();

//         logs.enable(LogType.BROWSER, Level.ALL);
//         logs.enable(LogType.DRIVER, Level.ALL);
//         options.setCapability("goog:loggingPrefs", logs);
//         options.addArguments("--remote-allow-origins=*");

//         System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

//         driver = new ChromeDriver(options);

//         driver.manage().window().maximize();
//     }

//     @AfterTest
//     public void endTest()
//     {
//         driver.close();
//         driver.quit();

//     }
// }