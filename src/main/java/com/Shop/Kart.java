package com.Shop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Kart {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://rahulshettyacademy.com/seleniumPractise/");
        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(3));
        String [] name ={"Brocolli","Cucumber","Mushroom"};
        List<String> a= Arrays.asList(name);
//        System.out.println(a);
        List<WebElement> products=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("h4.product-name")));
        int j=1;
        for(int i=0;i< products.size();i++){
           String []element= products.get(i).getText().split("-");
           String format=element[0].trim();
//            System.out.println(format);
           if(a.contains(format)){
               while(j<4) {
               WebElement increment = products.get(i).findElement(By.xpath("//div/div/following-sibling::div[@class='stepper-input']/a[@class='increment']"));

                   increment.click();
                   j++;
               }
               driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
               WebElement text= driver.findElement(By.xpath("//div/following-sibling::div[@class='stepper-input']/input"));
               System.out.println(text.getDomAttribute("Value"));
               System.out.println("Add to Cart :"+format);
           }

        }
        Procced(driver);
        driver.findElement(By.xpath("//button[text()='Place Order']")).click();
        WebElement country=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='wrapperTwo']//div//Select")));
        Select Name=new Select(country);
        Name.selectByVisibleText("India");
        WebElement check=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".chkAgree")));
       check.click();
        WebElement Button=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Proceed']")));
        Button.click();
        driver.quit();
        System.out.println("Test passed");
    }
    public static void Procced(WebDriver driver){
        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(5));
        driver.findElement(By.cssSelector(".cart-icon")).click();

//        show the invalid! promo
//        WebElement CheckOut=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='action-block']/button")));
//        CheckOut.click();
//        driver.findElement(By.xpath("//input[@placeholder='Enter promo code']")).sendKeys("Sayan@12");
//        driver.findElement(By.cssSelector(".promoBtn")).click();
//        WebElement promo=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
//        System.out.println(promo.getText());

//        show the sucess promo

        WebElement CheckOut=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='action-block']/button")));
        CheckOut.click();
        driver.findElement(By.xpath("//input[@placeholder='Enter promo code']")).sendKeys("rahulshettyacademy");
        driver.findElement(By.cssSelector(".promoBtn")).click();
        WebElement promo=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
        System.out.println(promo.getText());

    }
}
