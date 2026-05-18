package pages;

import core.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By campoUsuario = By.id("username");
    private final By campoSenha = By.id("password");
    private final By botaoSubmit = By.id("submit");
    private final By mensagemSucesso = By.cssSelector(".post-title");
    private final By mensagemErro = By.id("error");

    public void preencherUsuario(String usuario) {
        // TODO: chamar método escrever da BasePage.
    }

    public void preencherSenha(String senha) {
        // TODO: chamar método escrever da BasePage.
    }

    public void clicarEmSubmit() {
        // TODO: chamar método clicar da BasePage.
    }

    public String obterMensagemSucesso() {
        // TODO: chamar método obterTexto da BasePage.
        return null;
    }

    public String obterMensagemErro() {
        // TODO: chamar método obterTexto da BasePage.
        return null;
    }
}
