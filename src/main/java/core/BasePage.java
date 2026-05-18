package core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    protected WebDriver driver;

    public BasePage() {
        this.driver = DriverFactory.getDriver();
    }

    // TODO: implementar método para clicar em um elemento.
    protected void clicar(By locator) {
        // Exemplo esperado:
        // esperarElementoVisivel(locator).click();
    }

    // TODO: implementar método para escrever em um campo.
    protected void escrever(By locator, String texto) {
        // Exemplo esperado:
        // WebElement elemento = esperarElementoVisivel(locator);
        // elemento.clear();
        // elemento.sendKeys(texto);
    }

    // TODO: implementar método para obter texto de um elemento.
    protected String obterTexto(By locator) {
        // Exemplo esperado:
        // return esperarElementoVisivel(locator).getText();
        return null;
    }

    // TODO: implementar método de espera explícita.
    protected WebElement esperarElementoVisivel(By locator) {
        // Exemplo esperado:
        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return null;
    }
}
