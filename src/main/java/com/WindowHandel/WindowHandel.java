package com.WindowHandel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class WindowHandel {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        driver.findElement(By.cssSelector(".blinkingText")).click();
        Set<String> list=driver.getWindowHandles();
        Iterator<String>It= list.iterator();
        String parentId=It.next();
        String childId=It.next();
        driver.switchTo().window(childId);
        System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
       String email= driver.findElement(By.cssSelector(".im-para.red")).getText().split("mentor")[1].split(" ")[0];
       driver.switchTo().window(parentId);
       driver.findElement(By.id("username")).sendKeys(email);
    }
}
