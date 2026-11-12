package edu.sof309.snacky.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    public LoginPage(WebDriver driver, WebDriverWait wait) { this.driver = driver; this.wait = wait; }
    public LoginPage open(String baseUrl) { driver.get(baseUrl + "/login.html"); return this; }
    public LoginPage fill(String email, String password) {
        driver.findElement(By.id("login-email")).sendKeys(email);
        driver.findElement(By.id("login-password")).sendKeys(password);
        return this;
    }
    public void submit() { driver.findElement(By.cssSelector("form.check-form button[type='submit']")).click(); }
    public String result() { return wait.until(d -> d.findElement(By.cssSelector(".form-result"))).getText(); }
}
