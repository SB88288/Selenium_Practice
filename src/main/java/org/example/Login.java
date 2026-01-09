//package org.example;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//
//public class Login {
//    public static void main(String[] args) {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.myntra.com/");
//        Actions a = new Actions(driver);
////        WebElement password = driver.findElement(By.id("twotabsearchtextbox"));
//////        WebElement username = driver.findElement(By.name("field-keywords"));
////        WebElement loginBtn = driver.findElement(By.xpath("//input[@class='desktop-searchBar']"));
////  WebElement Search = driver.findElement(By.className("desktop-submit"));
//        WebElement loginBtn = driver.findElement(By.xpath("//div/input[@class='desktop-searchBar']"));
//        WebElement Search = driver.findElement(By.className("desktop-submit"));
////        WebElement loginBtn = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));
////        WebElement Search = driver.findElement(By.cssSelector("input#nav-search-submit-button"));
////        WebElement loginBtn = driver.findElement(By.linkText("BEAUTY"));
////
//////        username.sendKeys("sayan123");
////       a.sendKeys(password,"Redmi").perform();
////        using normal
//        loginBtn.sendKeys("puma");
////        loginBtn.click();
//        Search.click();
//        System.out.println("end");
////        using actions class
////        a.sendKeys(loginBtn,"Puma").perform();
////        a.click(Search).perform();
////        System.out.println("end");
////        driver.close();
//
//
//    }
//}

package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Login{
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
        driver.findElement(By.id("inputUsername")).sendKeys("Sayan");
        driver.findElement(By.name("inputPassword")).sendKeys("Sb@12345");
        driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();

//        print error
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());

//        click forgot password
        WebElement link=wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Forgot your password?")));
        link.click();

        // Reset-data
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Sayan");
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("sb882888@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("8250517106");
        WebElement reset=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button.reset-pwd-btn")));
        reset.click();

        //Print after set Password
        System.out.println(driver.findElement(By.xpath("//form/p")).getText());

//     GO_TO_LOGIN
        WebElement go_to_login=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/button[1]")));
        go_to_login.click();

        //Re-Data
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Sayan");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulshettyacademy");
//        WebElement checkbox=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#chkboxOne")));
//        checkbox.click();
//        WebElement checkBox_2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#chkboxTwo")));
//        checkBox_2.click();

//        WebElement checkbox=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='chkboxOne']")));
//        checkbox.click();
//        WebElement checkbox_2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='chkboxTwo']")));
//        checkbox_2.click();

        //using normal xpath
//        WebElement Click_Button= driver.findElement(By.xpath("//button[@class='submit signInBtn']"));

        //using explicit wait
        WebElement Click_Button= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='submit signInBtn']")));
        Click_Button.click();

        driver.quit();
//        driver.close();
        System.out.println("Test 1");
    }

}
