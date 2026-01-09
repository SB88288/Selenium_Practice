package com.Php;

import org.apache.commons.lang3.exception.ContextedRuntimeException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class UIInterface {
     public static void display(){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("http://qaclickacademy.com/practice.php");
//        WebElement footer= driver.findElement(By.id("gf-BIG"));
//        System.out.println(footer.findElements(By.tagName("a")).size());
//
////        WebElement count=footer.findElement(By.xpath("//table[@class='gf-t']/tbody/tr/td[1]"));
//
////        find second index size link
//        WebElement count=footer.findElement(By.xpath("//table[@class='gf-t']/tbody/tr/td[1]"));
//        List<WebElement> LIST=count.findElements(By.tagName("a"));
//        System.out.println(LIST.size());
//        System.out.println(footer.findElement(By.xpath("//table[@class='gf-t']/tbody/tr/td[1]")).getText());
//
////        click all link at a single time
//        for(int i=1;i<LIST.size();i++){
//            String link= Keys.chord(Keys.CONTROL,Keys.ENTER);
//            LIST.get(i).sendKeys(link);
//        }
//
//         Set<String> list=driver.getWindowHandles();
//         Iterator<String> it=list.iterator();
//
//         while(it.hasNext()){
//
//             driver.switchTo().window(it.next());
//             System.out.println(driver.getTitle());
//         }
         WebElement checkbox=driver.findElement(By.xpath("//input[@id='checkBoxOption2']"));
         checkbox.click();
         WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
         String option=driver.findElement(By.xpath("//div[@id='checkbox-example']/fieldset/label[2]")).getText();
         WebElement select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown-class-example")));
         Select dropdown=new Select(select);
         dropdown.selectByVisibleText(option);
         driver.findElement(By.xpath("//input[@placeholder='Enter Your Name']")).sendKeys(option);
         driver.findElement(By.id("alertbtn")).click();
         String msg=driver.switchTo().alert().getText();
         driver.switchTo().alert().accept();
//         System.out.println(msg);
         if(msg.contains(option)){
             System.out.println("Option is present:");
         }
         else{
             System.out.println("Option is not present");
         }
         driver.quit();
         System.out.println("Test passed");


    }
}
