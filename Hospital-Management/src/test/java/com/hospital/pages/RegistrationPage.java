package com.hospital.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
    private final WebDriver driver;
    public RegistrationPage(WebDriver driver) { this.driver = driver; }
    public void open(String baseUrl) { driver.get(baseUrl + "/register"); }
    public void registerPatient(String name, String email, String phone, String password) {
        driver.findElement(By.name("fullName")).sendKeys(name);
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("phone")).sendKeys(phone);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("confirmPassword")).sendKeys(password);
        driver.findElement(By.cssSelector("form")).submit();
    }
}
