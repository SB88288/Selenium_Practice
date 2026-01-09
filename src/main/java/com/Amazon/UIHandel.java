package com.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class UIHandel {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.amazon.in/");

        Actions a =new Actions(driver);
       WebElement hover= driver.findElement(By.id("icp-nav-flyout"));
       a.moveToElement(hover).build().perform();
//       WebElement Search= driver.findElement(By.id("twotabsearchtextbox"));
//       a.click(Search).sendKeys("puma").build().perform();

//       How to pass the value in Caps
        WebElement Search= driver.findElement(By.id("twotabsearchtextbox"));
        a.click(Search).keyDown(Keys.SHIFT).sendKeys("puma").build().perform();
//        How to handel right-click

        WebElement hover1= driver.findElement(By.id("icp-nav-flyout"));
        a.moveToElement(hover1).contextClick().build().perform();

    }
}
