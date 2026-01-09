package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Traversal {
    public static void main(String[] args) {
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
//   this is traverse from grandparent/parent/child
        System.out.println(driver.findElement(By.xpath("//header/div/button[1]")).getText());


//        this is sibling to sibling traversal(this is use get access when dynamic value come )
//        this the syntax
        System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[2]")).getText());


//        traver child to parent (to access the child)
//        this is syntax
        System.out.println(driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[2]")).getText());


//        traver child to parent to grand parent (to access the child of gran parent)
//        this is syntax

        WebElement link= driver.findElement(By.xpath("//header/div/button[1]/parent::div/parent::header/a"));
        System.out.println(link.getText());

        driver.quit();
        System.out.println("Test passed");
    }
}

