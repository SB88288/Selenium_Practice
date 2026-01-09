package com.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
        driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
        driver.findElement(By.id("password")).sendKeys("learning");
        WebElement radio=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[2]//span[2]")));
        radio.click();
        WebElement button=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='okayBtn']")));
        button.click();
        WebElement catagory=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@class='form-control']")));
        catagory.click();
        Select name=new Select(catagory);
        name.selectByVisibleText("Consultant");
        driver.findElement(By.id("terms")).click();
        WebElement signButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='signInBtn']")));
        signButton.click();
//        driver.switchTo().alert().accept();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Checkout")));
        List<WebElement> list= driver.findElements(By.cssSelector(".card-footer.btn-info"));
        for(int i=0;i<list.size();i++){
            list.get(i).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Checkout")));
        driver.quit();
        System.out.println("Test Passed");
    }
}
