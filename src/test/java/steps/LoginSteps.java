package steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Y;
import io.cucumber.java.es.Entonces;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.After;
import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginSteps {

    private WebDriver driver;

    @Dado("que el usuario abre la pagina de ACME Bank")
    public void abrirPagina() throws InterruptedException {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        String url = Paths.get(
                "src/test/resources/login_acmebank.html"
        ).toAbsolutePath().toUri().toString();

        driver.get(url);

        Thread.sleep(10000);
    }

    @Cuando("ingresa el usuario {string}")
    public void ingresarUsuario(String usuario) {

        driver.findElement(By.id("username"))
                .sendKeys(usuario);
    }

    @Y("ingresa la contraseña {string}")
    public void ingresarContrasena(String contrasena) {

        driver.findElement(By.id("password"))
                .sendKeys(contrasena);
    }

    @Y("hace clic en el boton Login")
    public void hacerClicLogin() {

        driver.findElement(By.id("loginBtn"))
                .click();
    }

    @Entonces("debe visualizar el mensaje {string}")
    public void validarMensaje(String mensajeEsperado)
            throws InterruptedException {

        String mensajeActual = driver
                .findElement(By.id("mensaje"))
                .getText();

        assertEquals(mensajeEsperado, mensajeActual);

        Thread.sleep(5000);
    }

    @After
    public void cerrarSesion() {
        if (driver != null) {
            driver.quit();
        }
    }

}
