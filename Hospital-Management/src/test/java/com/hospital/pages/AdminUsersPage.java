package com.hospital.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AdminUsersPage {
    private final WebDriver driver;
    public AdminUsersPage(WebDriver driver) { this.driver = driver; }
    public void open(String baseUrl) { driver.get(baseUrl + "/admin/users"); }
    public WebElement rowFor(String email) {
        return driver.findElement(By.xpath("//tr[.//*[normalize-space(text())='" + email + "']]"));
    }
    public void lock(String email) { confirm(email, "/admin/users/lock/"); }
    public void unlock(String email) { confirm(email, "/admin/users/unlock/"); }
    public void delete(String email) { confirm(email, "/admin/users/delete/"); }
    private void confirm(String email, String path) {
        rowFor(email).findElement(By.xpath(".//button[contains(@onclick,'" + path + "')]" )).click();
        driver.switchTo().alert().accept();
    }
}
