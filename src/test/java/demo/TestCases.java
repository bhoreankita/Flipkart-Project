package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    static ChromeDriver driver;

    @Test
    public void testCase01() throws InterruptedException
    {
       //Navigate to Flipkart site
        driver.get("https://www.flipkart.com/");

        System.out.println("Test case 1 started");
        
        Wrappers.searchBar(driver, By.xpath("//input[contains(@class, 'Pke_EE')]"), "Washing Machine"); 
        Thread.sleep(2000); 

        //Click on searchbutton
        Wrappers.searchButton(driver);
        Thread.sleep(2000);   

        //Popularity 
      //  Wrappers.sortTab(driver, "Popularity");
        Wrappers.clickOnElement(driver, By.xpath("//div[contains(text(), 'Popularity')]"));
        Thread.sleep(2000);

        //Get list of ratings
        List<WebElement> rating= driver.findElements(By.xpath("//span[contains(@id,'productRating')]"));
        Wrappers.ratingList(driver, rating);

        System.out.println("Test case 1 ended");
        
    }


    @Test
    public static void testCase02() throws InterruptedException
    {

        //Navigate to Flipkart site
        driver.get("https://www.flipkart.com/");

        //Search Washing Machine
        System.out.println("Test case 2 started");
        Wrappers.searchBar(driver, By.xpath("//input[@class='Pke_EE']") ,"iPhone"); 
        Wrappers.searchButton(driver);
        Thread.sleep(3000); 
        Wrappers.sortByPercentage(driver);
        System.out.println("Test case 2 ended");
        
    }

    @Test
    public static void testCase03() throws InterruptedException
    {
        //Navigate to Flipkart site
        driver.get("https://www.flipkart.com/");

        
        System.out.println("Test case 3 started");
        Wrappers.searchBar(driver, By.xpath("//input[@class='Pke_EE']") ,"Coffee Mug"); //Search Coffee mug
        Wrappers.searchButton(driver); // Search
        Thread.sleep(10000); 

        //Click on 4 and above
        WebElement star= driver.findElement(By.xpath("//div[@class='_6i1qKy' and contains(text(),'4')]"));
        star.click();
        Thread.sleep(3000);

        Wrappers.imageUrlAndTitleOfCoffeeMug(driver);
        Thread.sleep(4000);
         System.out.println("Test case 3 ended");
        
    }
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

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}