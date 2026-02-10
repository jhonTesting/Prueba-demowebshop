package co.com.choucair.runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "C:/Users/choucair/Desktop/ProyectosBaseSP&POM/ProyectoBasePOM/src/test/resources/features/autenticacionUsuario.feature",
        glue = "stepdefinitions",
        plugin = {
                "pretty",
                "html:targety/cucucmber-report.html."
        },

        monochrome = true

)

public class RegistrarRunner {

}
