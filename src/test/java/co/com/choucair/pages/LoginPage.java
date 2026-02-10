package co.com.choucair.pages;

import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.lang.annotation.Target;

import static java.lang.annotation.Target.*;

public class LoginPage {

WebDriver driver;

private By loginLink = By.linkText("Log in");
private By emailInput = By.id("Email");
private By passwordInput = By.linkText("Password");
private By loginButton = By.cssSelector("input.login-button");

public LoginPage(WebDriver driver){
    this.driver = driver;
}
 public void openLogin(){
    driver.findElement(loginLink).click();
 }
public void login(String email, String password){
    driver.findElement(emailInput).clear();
    driver.findElement(emailInput).sendKeys(email);
    driver.findElement(passwordInput).clear();
    driver.findElement(passwordInput).sendKeys(password);
    driver.findElement(loginButton).click();
}

}
