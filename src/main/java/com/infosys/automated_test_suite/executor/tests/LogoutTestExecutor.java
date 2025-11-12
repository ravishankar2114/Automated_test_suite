package com.infosys.automated_test_suite.executor.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;

@Component
public class LogoutTestExecutor {

    public String runTest() {

        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        String screenshotPath = null;

        try {
            driver.get("https://opensource-demo.orangehrmlive.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));

            // Login first
            driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
            driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            Thread.sleep(2000);

            // Click on profile icon
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-userdropdown-tab")));
            driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();

            Thread.sleep(1000);

            // Click Logout
            driver.findElement(By.xpath("//a[text()='Logout']")).click();

            Thread.sleep(2000);

            screenshotPath = takeScreenshot(driver);
            return "✅ Logout Test Passed|" + screenshotPath;

        } catch (Exception e) {
            screenshotPath = takeScreenshot(driver);
            return "❌ Logout Test Failed: " + e.getMessage() + "|" + screenshotPath;

        } finally {
            driver.quit();
        }
    }

    private String takeScreenshot(WebDriver driver) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String folder = "C:\\automated_screenshots\\";
            String filePath = folder + "screenshot_logout_" + System.currentTimeMillis() + ".png";
            File dest = new File(filePath);
            Files.copy(src.toPath(), dest.toPath());
            System.out.println("📸 Screenshot saved: " + filePath);
            return filePath;

        } catch (IOException e) {
            System.out.println("⚠ Screenshot failed: " + e.getMessage());
            return null;
        }
    }
}
