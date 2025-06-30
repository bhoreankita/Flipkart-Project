package demo.wrappers;


import java.text.NumberFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers 
{

    public static void searchBar(WebDriver driver, By locator, String text)
    {

        try{
            //Search Washing Machine
       
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); // Timeout set to 5 seconds
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator)); // Wait till element is visible
            WebElement searchBox= driver.findElement(locator);
            searchBox.clear();
            searchBox.sendKeys(text);
            searchBox.sendKeys(Keys.ENTER);

           }
        catch(Exception e){
 
            System.out.println("Exception :" +e.getMessage());
        }
    }

    public static void searchButton(WebDriver driver)
    {
         try{
        //searchButton.click(); 
        WebElement elem= driver.findElement(By.xpath("//button[@type='submit']"));
        elem.sendKeys(Keys.ENTER);
         }
         catch(Exception e){
 
             System.out.println("Exception :" +e.getMessage());
        }
    }



    //To get rating of the washing machine which has rating more than 4.0
    public static void ratingList(WebDriver driver, List<WebElement> ratingCount)
    {
      int count = 0;  
      try{
      for(WebElement starRate : ratingCount) //for each loop for rating 
      {
        if(Double.parseDouble(starRate.getText())<=4.0) //convert into double
        {
            count++;
        }
      }
      System.out.println("The count of items with rating less than or equal to 4 stars are : " +count);
      }
      catch(Exception e)
      {
         System.out.println("Exception :" +e.getMessage());
      }
    }


    //Display title and discount of the item whose discount is more than 17% 
    public static void sortByPercentage(WebDriver driver)
    {
        try
        {
          HashMap<String , String> iphoneTitleDiscount= new HashMap<>(); //Used to store discount
          List<WebElement> percentage=driver.findElements(By.xpath("//div[contains(@class,'tUxRFH')]//div[contains(@class,'UkUFwK')]/span")); //discount list of 24 washing machine
          for(WebElement discount : percentage)
          {
             String discountPercent = discount.getText().replaceAll("% off", ""); //replace special characters
             int discountNumbers= Integer.parseInt(discountPercent);
             
              if(discountNumbers>17)
             {
                
                 String title=discount.findElement(By.xpath("//div[contains(@class,'tUxRFH')]//div[contains(text(),'Apple iPhone 15 (Green, 128 GB)')]")).getText();
                 iphoneTitleDiscount.put(discountPercent, title);//store into map

             }

             for(Map.Entry<String, String> titleAndDiscount : iphoneTitleDiscount.entrySet())
             {
                 System.out.println("Iphone discount : " +titleAndDiscount.getKey()+ " and its title : " +titleAndDiscount.getValue());
             }
        
          }
    

       }
       catch(Exception e)
            {
            System.out.println("Exception :" +e.getMessage());
            }
}
       

    
    public static void imageUrlAndTitleOfCoffeeMug(WebDriver driver)
    {
        try
        {
         
        Set<Integer> userReviewSet = new HashSet<>(); //will store unique number of user rating 
       // System.out.println(userReviewSet);
        List<WebElement> coffeeMugList = driver.findElements(By.xpath("//div[@class='slAVV4']//span[@class='Wphh3N']")); //40 coffee mugs by using review
        
        
        for(WebElement userReviewElement : coffeeMugList)
        {
            
            int userReview= Integer.parseInt(userReviewElement.getText().replaceAll("[^\\d]", "")); // Converting into integer and replacing symbols
            userReviewSet.add(userReview);
        }
        
       
        List<Integer> userReviewCountList = new ArrayList<>(userReviewSet); //converting set into list
        Collections.sort(userReviewCountList,Collections.reverseOrder()); //sorting into descending order
        System.out.println(userReviewCountList+ "\n"); //[1,2,3,4,.......]2000
        LinkedHashMap<String, String> productMap= new LinkedHashMap<>(); // I am using this for sorting elements into proper order

        String numberFormat=null;
        NumberFormat usFormat = NumberFormat.getNumberInstance(Locale.US); 
        
         for(Integer numbers : userReviewCountList) // formating numbers into 2,000 format
         {
         
         numberFormat= usFormat.format(numbers);
         System.out.println(numberFormat);
         
            
             for(int i=1; i<=5; i++)
             {
            String formattedUserReviewCount = "("+usFormat.format(userReviewCountList.get(i)+")"); // (2,000)
            System.out.println(formattedUserReviewCount);
            String productTitle = driver.findElement(By.xpath("//div[@class='slAVV4']//span[contains(text(), '"+formattedUserReviewCount+"')]")).getText(); //will get title text
            String productImageUrl =driver.findElement(By.xpath("//div[@class,'slAVV4')]//span[contains(text(),'"+formattedUserReviewCount+"']")).getAttribute("src"); //will get image url
            String highestReviewCountAndProductTitle=String.valueOf(i+1)+ "Highest review count : " +formattedUserReviewCount+ "Title of Product" +productTitle;
            productMap.put(highestReviewCountAndProductTitle, productImageUrl); 
    
            }
         }
          
          //Print title and image url of coffee mug
          for(Map.Entry<String,String> productDetails : productMap.entrySet())
          {
            System.out.println(productDetails.getKey()+ "and product image url : "+productDetails.getValue());
          }
    }  
     catch(Exception e)
        {
            System.out.println("Exception :" +e.getMessage());
        }

// try{
//      // Get all product titles and image URLs
//         List<WebElement> titles = driver.findElements(By.xpath("//a[contains(@class, 'wjcEIp')]"));
//         List<WebElement> images = driver.findElements(By.xpath("//img[contains(@class, 'DByuf4')]"));

//         List<String> result = new ArrayList<>();
//         int size = Math.min(titles.size(), images.size());
        

//         for (int i = 0; i <=4; i++) {
//             String title = titles.get(i).getText();
//             String imageUrl = images.get(i).getAttribute("src");
//             result.add(title + "\n - " + imageUrl+ '\n');
//         }

//         System.out.println("Top 5 Coffee Mugs with 4 stars and above:");
//         for (String item : result) {
//             System.out.println(item +'\n');
//         }
//         System.out.println("Found " + titles.size() + " titles and " + images.size() + " images.");

// }catch(Exception e)

//     {
//         System.out.println("Exception :" +e.getMessage());
//     }
 }
   




 public static void clickOnElement(WebDriver driver, By locator)
    {
        try{

            JavascriptExecutor js= (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", locator);  //use js instead of normal click as it can scroll at element and click on it
        }
        catch(Exception e)
        {
            System.out.println("Exception :" +e.getMessage());
        }
    }




}


