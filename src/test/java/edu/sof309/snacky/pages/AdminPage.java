package edu.sof309.snacky.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    public AdminPage(WebDriver driver, WebDriverWait wait) { this.driver = driver; this.wait = wait; }
    public AdminPage open(String baseUrl) { driver.get(baseUrl + "/admin.html"); return this; }
    public String create(String name, String price, String category) {
        driver.findElement(By.id("product-name")).sendKeys(name);
        driver.findElement(By.id("product-price")).sendKeys(price);
        driver.findElement(By.id("product-category")).sendKeys(category);
        driver.findElement(By.id("product-submit")).click();
        driver.switchTo().alert().accept();
        WebElement row = wait.until(d -> d.findElement(By.xpath(
                "//div[contains(@class,'admin-product')][.//span[text()='" + name + "']]")));
        return row.getAttribute("data-product-id");
    }
    public void update(String productId, String name) {
        By row = row(productId);
        driver.findElement(row).findElement(By.cssSelector("button[data-action='edit']")).click();
        WebElement nameField = driver.findElement(By.id("product-name"));
        nameField.clear();
        nameField.sendKeys(name);
        driver.findElement(By.id("product-submit")).click();
        driver.switchTo().alert().accept();
        wait.until(d -> d.findElement(row).getText().contains(name));
    }
    public void delete(String productId) {
        driver.findElement(row(productId)).findElement(By.cssSelector("button[data-action='delete']")).click();
        driver.switchTo().alert().accept();
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(row(productId)));
    }
    private By row(String productId) { return By.cssSelector(".admin-product[data-product-id='" + productId + "']"); }
}
