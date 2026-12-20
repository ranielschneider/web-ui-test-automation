package modulos.produtos;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import paginas.LoginPage;

@DisplayName("Testes Web do módulo de produtos")
public class ProdutosTest {

    private WebDriver navegador;

    @BeforeEach
    public void beforeEach() {
        FirefoxOptions opcoes = new FirefoxOptions();

        if (System.getenv("CI") != null) {
            opcoes.addArguments("-headless");
        }

        navegador = new FirefoxDriver(opcoes);
        navegador.manage().window().maximize();
        navegador.get("http://165.227.93.41/lojinha-web/v2/");
    }

    @Test
    @DisplayName("Não é permitido registrar um produto com valor igual a zero")
    public void testNaoEPermitidoRegistrarProdutoComValorIgualAZero() {

        String mensagemToast = new LoginPage(navegador)
                .informarOUsuario("admin")
                .informarSenha("admin")
                .submeterFormularioDeLogin()
                .acessarFormularioDeAdicaoNovoProduto()
                .informarNomeDoProduto("Macbook Pro")
                .informarValorDoProduto("000")
                .informarCoresDoProduto("Preto, Branco")
                .submeterFormularioDeAdicaoComErro()
                .capturarMensagemApresentada();

        Assertions.assertEquals(
                "O valor do produto deve estar entre R$ 0,01 e R$ 7.000,00",
                mensagemToast
        );
    }

    @Test
    @DisplayName("Não é permitido registrar um produto com valor maior que 7.000")
    public void testNaoEPermitidoRegistrarProdutoComValorMaiorQueSeteMil() {

        String mensagemToast = new LoginPage(navegador)
                .informarOUsuario("admin")
                .informarSenha("admin")
                .submeterFormularioDeLogin()
                .acessarFormularioDeAdicaoNovoProduto()
                .informarNomeDoProduto("Macbook Pro")
                .informarValorDoProduto("7.001,00")
                .informarCoresDoProduto("Preto, Branco")
                .submeterFormularioDeAdicaoComErro()
                .capturarMensagemApresentada();

        Assertions.assertEquals(
                "O valor do produto deve estar entre R$ 0,01 e R$ 7.000,00",
                mensagemToast
        );
    }

    @Test
    @DisplayName("Adicionar produtos que estejam no limite de 0,01")
    public void testAdicionarProdutosComValorValido(){
        String mensagemToast = new LoginPage(navegador)
                .informarOUsuario("Admin")
                .informarSenha("admin")
                .submeterFormularioDeLogin()
                .acessarFormularioDeAdicaoNovoProduto()
                .informarNomeDoProduto("Macbook Pro")
                .informarValorDoProduto("001")
                .informarCoresDoProduto("Preto, Branco")
                .submeterFormularioDeAdicaoComSucesso()
                .capturarMensagemApresentada();

        Assertions.assertEquals("Produto adicionado com sucesso", mensagemToast);
    }

    @Test
    @DisplayName("Adicionar produtos com valor de 7.000,00")
    public void testAdicionarProdutoValorLimite(){
        String mensagemToast = new LoginPage(navegador)
                .informarOUsuario("admin")
                .informarSenha("admin")
                .submeterFormularioDeLogin()
                .acessarFormularioDeAdicaoNovoProduto()
                .informarNomeDoProduto("Macbook Pro")
                .informarValorDoProduto("700000")
                .informarCoresDoProduto("Preto, Azul")
                .submeterFormularioDeAdicaoComSucesso()
                .capturarMensagemApresentada();

        Assertions.assertEquals("Produto adicionado com sucesso", mensagemToast);

    }

    @AfterEach
    public void afterEach() {
        if (navegador != null) {
            navegador.quit();
        }
    }
}
