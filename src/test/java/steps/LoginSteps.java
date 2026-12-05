package steps;

import io.cucumber.java.es.Dado;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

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
}
