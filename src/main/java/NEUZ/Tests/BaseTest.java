package NEUZ.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected final String baseUrl = "https://app.neuzorg.com/";

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        // optional: run headless for CI
        // options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
    }

    @AfterMethod
    public void takeScreenshotOnFailure(ITestResult result) {
        if (!result.isSuccess()) {
            File scr = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            try {
                Path dst = Paths.get(System.getProperty("user.dir"), "screenshots",
                        result.getName() + "_" + System.currentTimeMillis() + ".png");
                Files.createDirectories(dst.getParent());
                Files.copy(scr.toPath(), dst, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Screenshot saved: " + dst.toString());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
