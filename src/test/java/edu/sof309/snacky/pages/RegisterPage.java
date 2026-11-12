package edu.sof309.snacky.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    public RegisterPage(WebDriver driver, WebDriverWait wait) { this.driver = driver; this.wait = wait; }
    public RegisterPage open(String baseUrl) { driver.get(baseUrl + "/register.html"); return this; }
    public RegisterPage fill(String name, String email, String password, String confirmation) {
        driver.findElement(By.id("register-name")).sendKeys(name);
        driver.findElement(By.id("register-email")).sendKeys(email);
        driver.findElement(By.id("register-password")).sendKeys(password);
        driver.findElement(By.id("register-confirm-password")).sendKeys(confirmation);
        return this;
    }
    public void submit() { driver.findElement(By.cssSelector("form.check-form button[type='submit']")).click(); }
    public String result() { return wait.until(d -> d.findElement(By.cssSelector(".form-result"))).getText(); }
}
