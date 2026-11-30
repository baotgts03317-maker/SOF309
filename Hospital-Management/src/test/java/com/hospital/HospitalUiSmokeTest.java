package com.hospital;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Import(HospitalTestDataConfiguration.class)
@ExtendWith(ExtentReportExtension.class)
class HospitalUiSmokeTest {
    @Value("${local.server.port}") int port;
    private WebDriver driver;

    @Test
    @Tag("smoke")
    void registersLogsInAndPerformsUserCrud() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1365,1000");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        String email = "patient-" + UUID.randomUUID() + "@example.test";
        String base = "http://127.0.0.1:" + port;

        driver.get(base + "/register");
        driver.findElement(By.name("fullName")).sendKeys("Bệnh nhân thử nghiệm");
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("phone")).sendKeys("0900000002");
        driver.findElement(By.name("password")).sendKeys("Patient123!");
        driver.findElement(By.name("confirmPassword")).sendKeys("Patient123!");
        driver.findElement(By.cssSelector("form")).submit();
        wait.until(ExpectedConditions.urlContains("/login"));

        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("Patient123!");
        driver.findElement(By.cssSelector("form")).submit();
        wait.until(ExpectedConditions.urlContains("/patient/dashboard"));

        driver.get(base + "/logout");
        driver.get(base + "/login");
        driver.findElement(By.name("email")).sendKeys("admin@example.test");
        driver.findElement(By.name("password")).sendKeys("DemoAdmin123!");
        driver.findElement(By.cssSelector("form")).submit();
        wait.until(ExpectedConditions.urlContains("/admin/dashboard"));
        driver.get(base + "/admin/users");

        String rowPath = "//tr[.//*[normalize-space(text())='" + email + "']]";
        WebElement row = wait.until(d -> d.findElement(By.xpath(rowPath)));
        assertTrue(row.getText().contains(email));
        row.findElement(By.xpath(".//button[contains(@onclick,'/admin/users/lock/')]")).click();
        driver.switchTo().alert().accept();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//tr[.//*[normalize-space(text())='" + email + "']]//button[contains(@onclick,'/admin/users/unlock/')]")));
        WebElement updatedRow = driver.findElement(By.xpath("//tr[.//*[normalize-space(text())='" + email + "']]"));
        updatedRow.findElement(By.xpath(".//button[contains(@onclick,'/admin/users/unlock/')]")).click();
        driver.switchTo().alert().accept();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//tr[.//*[normalize-space(text())='" + email + "']]//button[contains(@onclick,'/admin/users/lock/')]")));
        driver.findElement(By.xpath(rowPath + "//button[contains(@onclick,'/admin/users/delete/')]")).click();
        driver.switchTo().alert().accept();
        wait.until(ExpectedConditions.urlToBe(base + "/admin/users"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(rowPath)));
        assertTrue(driver.getPageSource().contains("Users Management"));
        assertTrue(!driver.getPageSource().contains(email), "Tài khoản bệnh nhân thử nghiệm vẫn còn trong danh sách");
    }

    @AfterEach
    void closeBrowser() { if (driver != null) driver.quit(); }
}
