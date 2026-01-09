package Og.Example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("http://the-internet.herokuapp.com/");
//        driver.findElement(By.linkText("Multiple Windows")).click();
//        driver.findElement(By.linkText("Click Here")).click();
//        Set<String>list=driver.getWindowHandles();
//        Iterator<String>It=list.iterator();
//        String parentId=It.next();
//        String childId=It.next();
//        driver.switchTo().window(childId);
//        System.out.println(driver.findElement(By.cssSelector(".example")).getText());
//        driver.switchTo().window(parentId);
//        System.out.println(driver.findElement(By.cssSelector(".example")).getText());


//        Handel Iframe
        driver.findElement(By.linkText("Nested Frames")).click();
//        driver.findElement(By.xpath("//frameset[@name='frameset-middle']"));
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-middle");
        System.out.println(driver.findElement(By.xpath("//div[@id='content']")).getText());
        driver.quit();
//        System.out.println("Test passed");
    }
}
