package com.Shop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class CalanderUI {
    public static void UI(){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
        String monthname="5";
        String day="20";
        String year="2030";

        String [] Expected={monthname,day,year};
        driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();
        driver.findElement(By.cssSelector(".react-calendar__navigation__label__labelText ")).click();
        driver.findElement(By.cssSelector(".react-calendar__navigation__label__labelText ")).click();
        driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
        driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(Integer.parseInt(monthname)-1).click();
        driver.findElement(By.xpath("//abbr[text()='"+day+"']")).click();

        List<WebElement> list=driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));

        for(int i=0;i< list.size();i++){
            System.out.println(list.get(i).getDomAttribute("value"));
            Assert.assertEquals(list.get(i).getDomAttribute("value"),Expected[i]);
        }
        driver.quit();
        System.out.println("Test is succed");
    }
}
