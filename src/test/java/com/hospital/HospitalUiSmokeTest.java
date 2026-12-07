package com.hospital;

import com.hospital.pages.AdminUsersPage;
import com.hospital.pages.LoginPage;
import com.hospital.pages.RegistrationPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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
        options.addArguments(
                "--headless=new",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-background-networking",
                "--host-resolver-rules=MAP cdn.jsdelivr.net 127.0.0.1",
                "--window-size=1365,1000"
        );
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        String email = "patient-" + UUID.randomUUID() + "@example.test";
        String base = "http://127.0.0.1:" + port;
        RegistrationPage registration = new RegistrationPage(driver);
        LoginPage login = new LoginPage(driver);
        AdminUsersPage users = new AdminUsersPage(driver);

        registration.open(base);
        registration.registerPatient("Bệnh nhân thử nghiệm", email, "0900000002", "Patient123!");
        wait.until(ExpectedConditions.urlContains("/login"));

        login.login(email, "Patient123!");
        wait.until(ExpectedConditions.urlContains("/patient/dashboard"));

        driver.get(base + "/logout");
        login.open(base);
        login.login("admin@example.test", "DemoAdmin123!");
        wait.until(ExpectedConditions.urlContains("/admin/dashboard"));
        users.open(base);

        String rowPath = "//tr[.//*[normalize-space(text())='" + email + "']]";
        wait.until(d -> users.rowFor(email));
        assertTrue(users.rowFor(email).getText().contains(email));
        users.lock(email);
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.xpath(rowPath + "//button[contains(@onclick,'/admin/users/unlock/')]") ));
        users.unlock(email);
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.xpath(rowPath + "//button[contains(@onclick,'/admin/users/lock/')]") ));
        users.delete(email);
        wait.until(ExpectedConditions.urlToBe(base + "/admin/users"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(org.openqa.selenium.By.xpath(rowPath)));
        assertTrue(driver.getPageSource().contains("Users Management"));
        assertTrue(!driver.getPageSource().contains(email), "Tài khoản bệnh nhân thử nghiệm vẫn còn trong danh sách");
    }

    @AfterEach
    void closeBrowser() { if (driver != null) driver.quit(); }
}
