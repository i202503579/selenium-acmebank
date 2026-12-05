package pe.cibertec.seleniumacmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import java.time.Duration;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

    class LoginAcmeBankTest {

        private WebDriver driver;

        @BeforeEach
        void setUp() throws Exception {

            // 1 y 2. Inicializar Chrome WebDriver
            driver = new ChromeDriver();

            // 3. Maximizar ventana
            driver.manage().window().maximize();

            // 4. Eliminar cookies
            driver.manage().deleteAllCookies();

            // 5. Espera implícita de 10 segundos
            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));

            // 6. Navegar al HTML
            String ruta = Path.of("src/test/resources/login_acmebank.html")
                    .toAbsolutePath()
                    .toUri()
                    .toString();

            driver.get(ruta);
        }

        @Test
        void verificarAperturaPaginaLogin() {
            assertEquals("ACME Bank - Login", driver.getTitle());

        }
        @Test
        void escenario1_loginExitoso() {
            driver.findElement(By.id("username")).sendKeys("admin");
            driver.findElement(By.id("password")).sendKeys("12345");
            driver.findElement(By.id("loginBtn")).click();

            String mensaje = driver.findElement(By.id("mensaje")).getText();

            assertEquals("Bienvenido, admin", mensaje);
        }
        @Test
        void escenario2_credencialesInvalidas() {
            driver.findElement(By.id("username")).sendKeys("usuario");
            driver.findElement(By.id("password")).sendKeys("incorrecta");
            driver.findElement(By.id("loginBtn")).click();

            String mensaje = driver.findElement(By.id("mensaje")).getText();

            assertEquals("Credenciales inválidas", mensaje);
        }
    }


