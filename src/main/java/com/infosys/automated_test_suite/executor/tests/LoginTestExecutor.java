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
public class LoginTestExecutor {

    public String runTest() {

        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        String screenshotPath = null;

        try {
            driver.get("https://opensource-demo.orangehrmlive.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));

            driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
            driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            Thread.sleep(3000);

            // ✅ Take screenshot after success
            screenshotPath = takeScreenshot(driver);

            return "✅ Login Test Passed|Screenshot: " + screenshotPath;

        } catch (Exception e) {
            // ✅ Take screenshot and capture error details
            screenshotPath = takeScreenshot(driver);

            String errorType = e.getClass().getSimpleName();
            String errorMessage = e.getMessage();

            // ✅ Return both reason and screenshot path
            return "❌ Login Test Failed - " + errorType + ": " + errorMessage + " | Screenshot: " + screenshotPath;

        } finally {
            driver.quit();
        }
    }

    private String takeScreenshot(WebDriver driver) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String folder = "C:\\automated_screenshots\\";
            String filePath = folder + "screenshot_" + System.currentTimeMillis() + ".png";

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
