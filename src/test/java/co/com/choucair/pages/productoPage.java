package co.com.choucair.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class productoPage {
    WebDriver driver;
    private By product = By.linkText("Buuild your own computer");
    private By adtoCart = By.id("add-to-cart-button-16");
    private By shoppingCart = By.linkText("Shopping cart");
    private By terms = By.id("termsofservice");
    private By checkout = By.id("checkout");

    public productoPage(WebDriver driver){
        this.driver = driver;
    }
    public void selectProduct(){
        driver.findElement(product).click();
    }
    public void addProductToCart(){
        driver.findElement(adtoCart).click();
    }
    public void gotoCheckout(){
        driver.findElement(shoppingCart).click();
        driver.findElement(terms).click();
        driver.findElement(checkout).click();
    }
}