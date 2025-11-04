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
import demo.wrappers.Wrappers;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrapper;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    @Test
    public void testCase01() throws InterruptedException {
       
        wrapper.navigateTo("https://forms.gle/wjPkzeSEk1CM7KgGA");
        Thread.sleep(3000);

        By nameTextBox = By.xpath("//div[@role='listitem']//input[@type='text']");
        wrapper.enterText(nameTextBox, "Crio Learner");
        Thread.sleep(1000);

        long epochTime = System.currentTimeMillis() / 1000;
        By whyAutomationPracticeInputField = By.xpath("//textarea[@aria-label='Your answer']");
        String answerTextWhyAutomationPractice = "I want to be the best QA Engineer! " + epochTime;
        wrapper.enterText(whyAutomationPracticeInputField, answerTextWhyAutomationPractice);
        Thread.sleep(1000);
        System.out.println("Entered answer: " + answerTextWhyAutomationPractice);

        wrapper.clickRadioButton(By.xpath("(//div[@class='AB7Lab Id5V1'])[2]"));
        Thread.sleep(1000);

        wrapper.selectCheckBoxOptions("Java", "Selenium", "TestNG");
        Thread.sleep(1000);

        wrapper.selectFromDropdown("Mr");

        Thread.sleep(1000);

        wrapper.enterDateMinusDays(7);

        Thread.sleep(1000);

        wrapper.enterCurrentTime();

        Thread.sleep(1000); 

        wrapper.clickButton("//span[contains(text(),'Submit')]");

        Thread.sleep(5000); 

        wrapper.printSuccessMessage();


    }
     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        wrapper = new Wrappers(driver);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}
