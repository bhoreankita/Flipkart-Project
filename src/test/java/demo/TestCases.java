package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    static ChromeDriver driver;

    //Test case 1 demonstrate if email field is blank
    @Test(enabled= false)
    public void testCase01() throws InterruptedException
    {
        System.out.println("Test case 1 started");
        driver.get("https://ernx-consumer.vercel.app/login");
        WebElement email = driver.findElement(By.xpath("//input[@name='email']")); 
        email.clear();
        email.sendKeys("");
        WebElement nextButton = driver.findElement(By.xpath("//button[@type='submit']"));
        nextButton.click();
        Thread.sleep(2000);
        System.out.println("Test case 1 ended"); 
    }

    //Test case 2 demonstrate if email field have invalid email
    @Test(enabled= false)
    public void testCase02() throws InterruptedException
    {
        System.out.println("Test case 1 started");
        driver.get("https://ernx-consumer.vercel.app/login");
        WebElement email = driver.findElement(By.xpath("//input[@name='email']")); 
        email.clear();
        email.sendKeys("bhoreankita");
        WebElement nextButton = driver.findElement(By.xpath("//button[@type='submit']"));
        nextButton.click();
        Thread.sleep(2000);
        System.out.println("Test case 1 ended"); 
    }

    //Test case 3 demonstrate if email is entered
    @Test(enabled = true)
    public void testCase03() throws InterruptedException
    {
       //Navigate to ERNX site
        driver.get("https://ernx-consumer.vercel.app/login");

        System.out.println("Test case 3 started");
        
        Thread.sleep(2000);
        WebElement email = driver.findElement(By.xpath("//input[@name='email']")); 
        email.clear();
        email.sendKeys("vrh52k+2u9hi866k76f8@sharklasers.com"); //use temp email to get otp
        WebElement nextButton = driver.findElement(By.xpath("//button[@type='submit']"));
        nextButton.click();
        Thread.sleep(2000);
        driver.get("https://ernx-consumer.vercel.app/login/otp");
        Thread.sleep(20000);
        WebElement SignInButton = driver.findElement(By.xpath("//button[contains(text(),'Sign In ')]"));
        SignInButton.click();
        Thread.sleep(5000);
        System.out.println("Test case 3 ended"); 
        
    }

    @Test(enabled = true)
    public void testCase04() throws InterruptedException
    {
       //Navigate to ERNX site
        driver.get("https://ernx-consumer.vercel.app/login");

        driver.get("https://ernx-consumer.vercel.app/addchild/basics?reset=true");


        System.out.println("Test case 4 started");
        Thread.sleep(2000);
        WebElement nickName = driver.findElement(By.xpath("//input[contains(@class, 'border')]")); 
        nickName.clear();
        nickName.sendKeys("Anki"); 
        WebElement gender = driver.findElement(By.xpath("//div[contains(@class,'p-3 gap-2 justify-center flex flex-col')][1]"));
        gender.click();
        WebElement nextButtonClick = driver.findElement(By.xpath("//button[contains(text(), \"Next\")]"));
        nextButtonClick.click();
        Thread.sleep(5000);
        System.out.println("Test case 4 ended"); 
        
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