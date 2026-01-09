package com.HelloBooks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Login {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        String email="Sb2564@gmail.com";
        driver.get("https://dev.hellobooks.ai/");

        driver.findElement(By.id("input_your_working_email")).sendKeys(email);
    }
}
