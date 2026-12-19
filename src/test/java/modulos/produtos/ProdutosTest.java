package modulos.produtos;

import java.time.Duration;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import paginas.LoginPage;

@DisplayName("Testes Web do módulo de produtos")
public class ProdutosTest {

    private WebDriver navegador;


    @BeforeEach
    public void beforeEach(){

        // Abrir o navegador
        this.navegador = new FirefoxDriver();

        // Maximizar a tela
        navegador.manage().window().maximize();

        // Navegar para a loja web
        navegador.get("http://165.227.93.41/lojinha-web/v2/");

        System.out.println(navegador.getTitle());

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
                .informarCoresDosProduto("Preto, Branco")
                .submeterFormularioDeAdicaoComErro()
                .capturarMenagemApresentada();

        // Validar a mensagem de erro
        Assertions.assertEquals("O valor do produto deve estar entre R$ 0,01 e R$ 7.000,00", mensagemToast);

    }

    @Test
    @DisplayName("Não é permitido registrar um produto com valor maior que 7.000")
    public void testNaoEPermitidoRegistrarProdutoComValorMaiorQueSeteMil(){

        String mensagemToast = new LoginPage(navegador)
                .informarOUsuario("admin")
                .informarSenha("admin")
                .submeterFormularioDeLogin()
                .acessarFormularioDeAdicaoNovoProduto()
                .informarNomeDoProduto("Macbook Pro")
                .informarValorDoProduto("7.001,00")
                .informarCoresDosProduto("Preto, Branco")
                .submeterFormularioDeAdicaoComErro()
                .capturarMenagemApresentada();

        Assertions.assertEquals("O valor do produto deve estar entre R$ 0,01 e R$ 7.000,00", mensagemToast);


    }

    @AfterEach
    public void afterEach (){
        navegador.quit();
    }
}
