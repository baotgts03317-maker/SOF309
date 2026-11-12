package edu.sof309.snacky;

import com.sun.net.httpserver.HttpServer;
import edu.sof309.snacky.pages.AdminPage;
import edu.sof309.snacky.pages.CartPage;
import edu.sof309.snacky.pages.LoginPage;
import edu.sof309.snacky.pages.RegisterPage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ExtentReportExtension.class)
class SnackyUiTest {
    private static final int PORT = 8765;
    private static final String BASE_URL = "http://127.0.0.1:" + PORT;
    private static HttpServer server;
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    static void startStaticServer() throws IOException {
        Path root = Path.of(System.getProperty("snacky.web.root", ".")).toRealPath();
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", PORT), 0);
        server.createContext("/", exchange -> {
            String requestPath = exchange.getRequestURI().getPath();
            if (requestPath.equals("/")) requestPath = "/index.html";
            Path file = root.resolve(requestPath.substring(1)).normalize();
            if (!file.startsWith(root) || !Files.isRegularFile(file)) {
                exchange.sendResponseHeaders(404, -1);
                exchange.close();
                return;
            }
            String type = requestPath.endsWith(".html") ? "text/html; charset=utf-8"
                    : requestPath.endsWith(".css") ? "text/css; charset=utf-8"
                    : requestPath.endsWith(".js") ? "text/javascript; charset=utf-8"
                    : "application/octet-stream";
            byte[] content = Files.readAllBytes(file);
            exchange.getResponseHeaders().set("Content-Type", type);
            exchange.sendResponseHeaders(200, content.length);
            exchange.getResponseBody().write(content);
            exchange.close();
        });
        server.start();
    }

    @AfterAll
    static void stopStaticServer() {
        if (server != null) server.stop(0);
    }

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1365,1000");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(BASE_URL + "/index.html");
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("localStorage.clear()");
        driver.navigate().refresh();
    }

    @org.junit.jupiter.api.AfterEach
    void closeBrowser() {
        if (driver != null) driver.quit();
    }

    @Test
    @Tag("smoke")
    void registerLoginAndProductCrud() {
        String email = "student-" + UUID.randomUUID() + "@example.test";
        RegisterPage register = new RegisterPage(driver, wait).open(BASE_URL)
                .fill("Snacky Student", email, "snacky123", "snacky123");
        register.submit();
        assertTrue(register.result().contains("Đăng ký thành công"));

        LoginPage login = new LoginPage(driver, wait).open(BASE_URL).fill(email, "snacky123");
        login.submit();
        assertTrue(login.result().contains("đăng nhập thành công"));

        String productName = "UI CRUD " + UUID.randomUUID();
        String updatedName = productName + " edited";
        AdminPage admin = new AdminPage(driver, wait).open(BASE_URL);
        String productId = admin.create(productName, "12500", "Snack");
        assertNotNull(productId);
        admin.update(productId, updatedName);
        admin.delete(productId);
    }

    @Test
    void cartQuantityAndTotalUpdate() {
        driver.get(BASE_URL + "/products.html");
        driver.findElement(By.cssSelector(".product-card button")).click();
        driver.switchTo().alert().accept();
        CartPage cart = new CartPage(driver, wait).open(BASE_URL);
        String initialTotal = cart.total();
        cart.increaseFirstItem();
        assertNotEquals(initialTotal, cart.total());
        cart.removeFirstItem();
        assertTrue(cart.isEmpty());
    }
}
