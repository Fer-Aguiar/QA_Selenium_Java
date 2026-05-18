package tests;

import core.DriverFactory;
import core.Environment;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class PrimeiroTeste {

    private LoginPage loginPage;

    @BeforeMethod
    public void prepararTeste() {
        DriverFactory.getDriver().get(Environment.URL_BASE);
        loginPage = new LoginPage();
    }

    @Test
    public void deveRealizarLoginComSucesso() {
        // Dados do site Practice Test Automation:
        // usuário: student
        // senha: Password123

        // TODO: preencher usuário.
        // TODO: preencher senha.
        // TODO: clicar em submit.
        // TODO: validar mensagem de sucesso.

        Assert.assertTrue(true, "Teste inicial ainda precisa ser implementado pelos alunos.");
    }

    @AfterMethod
    public void finalizarTeste() {
        DriverFactory.fecharDriver();
    }
}
