package modulos.produtos;

import java.time.Duration;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@DisplayName("Testes Web do módulo de produtos")
public class ProdutosTest {

    private WebDriver navegador;
    private WebDriverWait espera;


    @BeforeEach
    public void beforeEach(){

        // Abrir o navegador
        this.navegador = new FirefoxDriver();

        // Maximizar a tela
        navegador.manage().window().maximize();

        // Navegar para a loja web
        navegador.get("http://165.227.93.41/lojinha-web/v2/");

        System.out.println(navegador.getTitle());

        // Criar espera explícita
        this.espera = new WebDriverWait(navegador, Duration.ofSeconds(10));

    }

    @Test
    @DisplayName("Não é permitido registrar um produto com valor igual a zero")
    public void testNaoEPermitidoRegistrarProdutoComValorIgualAZero() {


        // Fazer login
        this.navegador.findElement(By.cssSelector("label[for='usuario']")).click();
        this.navegador.findElement(By.id("usuario")).sendKeys("admin");

        this.navegador.findElement(By.cssSelector("label[for='senha']")).click();
        this.navegador.findElement(By.id("senha")).sendKeys("admin");

        this.navegador.findElement(By.cssSelector("button[type='submit']")).click();

        // Aguardar o redirecionamento para a página de produtos
        espera.until(ExpectedConditions.urlContains("/produto"));

        // Ir para a tela de registro de produto
        navegador.findElement(By.cssSelector("a[href*='/produto/novo']")).click();

        // Preencher os dados do produto com valor igual a zero
        navegador.findElement(By.id("produtonome")).sendKeys("MacBook Pro");
        navegador.findElement(By.id("produtovalor")).sendKeys("000");
        navegador.findElement(By.id("produtocores")).sendKeys("Preto, Azul, Amarelo");

        // Submeter o formulário
        navegador.findElement(By.id("btn-salvar")).click();

        // Aguardar a mensagem de erro aparecer
        espera.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast.rounded")));

        // Recolher o texto da mensagem
        String mensagemToast = navegador.findElement(By.cssSelector(".toast.rounded")).getText();

        // Validar a mensagem de erro
        Assertions.assertEquals("O valor do produto deve estar entre R$ 0,01 e R$ 7.000,00", mensagemToast);

    }
    @AfterEach
    public void afterEach (){
        navegador.quit();
    }
}
