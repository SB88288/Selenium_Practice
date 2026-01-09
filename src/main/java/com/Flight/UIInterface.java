package com.Flight;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.List;

public class UIInterface {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));

//        handel autosuggeston
        driver.findElement(By.id("autosuggest")).sendKeys("Ind");
        List<WebElement>autosuggest=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//li[@class='ui-menu-item']//a")));

        for(WebElement option:autosuggest){
            if(option.getText().equalsIgnoreCase("India")){
                option.click();
                break;
            }
        }
//        for one way trip
        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
        if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("0.5"))
        {
            Assert.assertTrue(true);
        }
        else{
            Assert.assertFalse(false);
        }

//        handel after clicking radio button
// this using for a round trip

//        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
//        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
//        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
//        if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
//        {
//            Assert.assertTrue(true);
//        }
//        else{
//            Assert.assertTrue(false);
//        }



//        handel dynamic dropdown
        WebElement Departure=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ctl00_mainContent_ddl_originStation1_CTXT")));
        Departure.click();
        driver.findElement(By.xpath("//a[@value='CCU']")).click();
        WebElement arrival=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ctl00_mainContent_ddl_destinationStation1_CTXT")));
        arrival.click();
//        driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR']//a[@value='BOM']")).click();
        driver.findElement(By.xpath("(//a[@value='BOM'])[2]")).click();


//        handel calendar date(Departure-date)
        WebElement calender=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ui-state-default.ui-state-active")));
        calender.click();

//        handel arrival date


//        handel  Static_dropdwon looping
        WebElement looping=wait.until(ExpectedConditions.elementToBeClickable(By.id("divpaxinfo")));
        looping.click();
        int i=1,j=1;
        while(i<5){
            driver.findElement(By.id("hrefIncAdt")).click();
            driver.findElement(By.id("hrefIncChd")).click();
            driver.findElement(By.id("hrefIncInf")).click();
            i++;
        }
//        while(j<5){
//            driver.findElement(By.id("hrefIncChd")).click();
//            j++;
//        }
        driver.findElement(By.id("btnclosepaxoption")).click();
//        compare expection output and excet output using assertsion
        Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(),"5 Adult, 4 Child, 4 Infant");

        System.out.println(driver.findElement(By.id("divpaxinfo")).getText());


//        Handel the static dropdown
        WebElement StaticDropdown =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ctl00_mainContent_DropDownListCurrency")));
        Select dropdown= new Select(StaticDropdown);
        dropdown.selectByIndex(1);
        System.out.println(dropdown.getFirstSelectedOption().getText());
        dropdown.selectByValue("USD");
        System.out.println(dropdown.getFirstSelectedOption().getText());
        dropdown.selectByVisibleText("AED");
        System.out.println(dropdown.getFirstSelectedOption().getText());

//              HANDEL CHECKBOXES

//        System.out.println(driver.findElement(By.cssSelector("input#ctl00_mainContent_chk_friendsandfamily")).isSelected());
//        WebElement checkbox=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@id,'ctl00_mainContent_chk_friendsandfamily')]")));
//        checkbox.click();
//        System.out.println(driver.findElement(By.xpath("//input[starts-with(@id,'friendsandfamily')]")).isSelected());

//        USING ASSERTSION

        Assert.assertFalse(driver.findElement(By.cssSelector("input#ctl00_mainContent_chk_friendsandfamily")).isSelected());
        WebElement checkbox=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@id,'ctl00_mainContent_chk_friendsandfamily')]")));
        checkbox.click();
        Assert.assertTrue(driver.findElement(By.cssSelector("input#ctl00_mainContent_chk_friendsandfamily")).isSelected());



//        click submit button
        driver.findElement(By.xpath("//input[@id='ctl00_mainContent_btn_FindFlights']")).click();

//        driver.close();
        driver.quit();
        System.out.println("Test is succed");



    }
}

