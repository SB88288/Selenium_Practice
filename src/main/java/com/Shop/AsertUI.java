package com.Shop;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class AsertUI {
    public static void display(){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("http://qaclickacademy.com/practice.php");
        String country="ind";
//       WebElement Table= driver.findElement(By.id("product"));
//        List<WebElement>list=driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr"));
//        System.out.println(list.size());
//        List<WebElement>row=driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr/th"));
//        System.out.println(row.size());
//        List<WebElement> table=Table.findElements(By.tagName("tr")).get(2).findElements(By.tagName("td"));
//        System.out.println(table.get(2).getText());
        driver.findElement(By.id("autocomplete")).sendKeys(country);
        List<WebElement>list=driver.findElements(By.xpath("//li[@class='ui-menu-item']"));
        for(WebElement option:list){
            if(option.getText().equalsIgnoreCase("India")){
                option.click();
            }
        }
        System.out.println(driver.findElement(By.id("autocomplete")).getDomAttribute("value"));

        driver.quit();

    }
}
