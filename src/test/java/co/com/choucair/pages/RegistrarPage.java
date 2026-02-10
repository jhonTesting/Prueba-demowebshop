package co.com.choucair.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrarPage {
    WebDriver driver;
    private By registerLink = By.linkText("Register");
    private By genderMale = By.id("gender-male");
    private By firstName = By.id("FirstName");
    private By lastname = By.id("LastName");
    private By email = By.id("Email");
    private By confirmPassword = By.id("ConfirmPassword");
    private By password = By.id("Password");
    private By registerButton = By.id("register-button");

    //clase para hacer uso del webdrver
    public RegistrarPage(WebDriver driver){
        this.driver = driver;
    }

    public void openRegister(){
        driver.findElement(registerLink).click();
    }
    public void registerUser(String name, String last, String mail, String pass){
        driver.findElement(genderMale).click();
        driver.findElement(firstName).sendKeys(name);
        driver.findElement(lastname).sendKeys(last);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(pass);
        driver.findElement(registerButton).click();
    }
}
