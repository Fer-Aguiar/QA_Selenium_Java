package core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static WebDriver driver;

    private DriverFactory() {
        // Evita que a classe seja instanciada.
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            iniciarDriver();
        }
        return driver;
    }

    public static void iniciarDriver() {
        // TODO: Explique para os alunos o papel do WebDriverManager.
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        // TODO: Os alunos podem alterar/adicionar configurações do navegador aqui.
        driver = new ChromeDriver(options);
    }

    public static void fecharDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
