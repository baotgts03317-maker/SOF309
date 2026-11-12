package edu.sof309.snacky.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    public CartPage(WebDriver driver, WebDriverWait wait) { this.driver = driver; this.wait = wait; }
    public CartPage open(String baseUrl) { driver.get(baseUrl + "/cart.html"); return this; }
    public String total() { return driver.findElement(By.id("cart-total")).getText(); }
    public void increaseFirstItem() {
        WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart-item")));
        item.findElement(By.cssSelector("button[data-action='increase']")).click();
    }
    public void removeFirstItem() {
        driver.findElement(By.cssSelector(".cart-item button[data-action='remove']")).click();
    }
    public boolean isEmpty() { return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".empty-cart"))).isDisplayed(); }
}
