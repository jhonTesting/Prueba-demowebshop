package co.com.choucair.stepdefinitions;

import co.com.choucair.pages.LoginPage;
import co.com.choucair.pages.RegistrarPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;


public class RegistrarStepDefinition {

    WebDriver driver;
    RegistrarPage registrarPage;
    LoginPage loginPage;

    String email;
    String password = "Test123.";

    @Given("Estoy en la pagina principal de registro")
    public void userOnPage(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com");

        registrarPage = new RegistrarPage(driver);
        loginPage = new LoginPage(driver);
    }
    @When("completo los datos del nuevo usuario")
    public void userRegistro(){
        email = "test_23@gmail.com";
        registrarPage.openRegister();
        registrarPage.registerUser("Juan", "User", email, password);
    }
    @Then("el usuario deberia ver mensaje exitoso")
    public void registrationSuccess(){
       assertTrue(driver.getPageSource().contains("Your registration completed"));
    }

}
