package co.com.choucair.stepdefinitions;

import co.com.choucair.pages.productoPage;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class productCartStepDefinitions {
    WebDriver driver;

    productoPage  productPage;

    @Given(" el usuario logueado en la aplicacion")
    public void usuarioogueado(){
        driver = new ChromeDriver();

    }
}
