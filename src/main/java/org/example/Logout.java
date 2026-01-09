package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Logout {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        String password=getPassword(driver);
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
//        Actions a=new Actions(driver);
//       Longing attend
        WebElement username=driver.findElement(By.id("inputUsername"));
        username.sendKeys("Sayan");
        WebElement password1= driver.findElement(By.name("inputPassword"));
        password1.sendKeys(password);
        driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();

        System.out.println(driver.findElement(By.tagName("p")).getText());

        // using Assert class
//        Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("p")));
        System.out.println(message.getText());


//         WebElement logout=driver.findElement(By.xpath("//button[contains(@class,'logout')]"));
//         logout.click();
        WebElement logout=driver.findElement(By.xpath("//button[starts-with(@class,'log')]"));
        logout.click();
        driver.close();
        System.out.println("Test");
    }

    public static String getPassword( WebDriver driver) throws InterruptedException{
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(3));
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        WebElement forgot= wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Forgot your password?")));
        forgot.click();
//        Thread.sleep(1000);
        WebElement Reset_login= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='reset-pwd-btn']")));
        Reset_login.click();
        WebElement Text=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("form p")));
        String PasswordText=Text.getText();
        String [] PasswordArray=PasswordText.split("'");
        String password=PasswordArray[1];
        return password;
    }
}
