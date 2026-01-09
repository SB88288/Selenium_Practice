package com.Angular;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Form {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/angularpractice/");

//        driver.findElement(By.cssSelector(".form-control.ng-untouched.ng-pristine.ng-invalid")).sendKeys("Sayan");

        driver.findElement(By.className("form-control")).sendKeys("Sayan");
        driver.findElement(By.xpath("//input[@class='form-control ng-untouched ng-pristine ng-invalid']")).sendKeys("rahulbiswas@gmail.com");
        driver.findElement(By.xpath("//input[@id='exampleInputPassword1']")).sendKeys("Sb@123456");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
        WebElement checkbox=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='exampleCheck1']")));
        checkbox.click();
        WebElement Gender=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleFormControlSelect1")));
        Select Dropdown=new Select(Gender);
        Dropdown.selectByIndex(0);
        driver.findElement(By.id("inlineRadio1")).click();
        WebElement calander=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@class='form-control']")));
        calander.sendKeys("29-01-2003");
        driver.findElement(By.cssSelector(".btn.btn-success")).click();

        System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText());
        driver.quit();
        System.out.println("Test passed");

    }
}
