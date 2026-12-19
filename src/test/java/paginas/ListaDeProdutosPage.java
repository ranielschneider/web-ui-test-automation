package paginas;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ListaDeProdutosPage {

    private WebDriver navegador;

    public ListaDeProdutosPage(WebDriver navegador) {
        this.navegador = navegador;
    }

    public FormularioDeAdicaoDeProdutoPage acessarFormularioDeAdicaoNovoProduto() {

        WebDriverWait espera = new WebDriverWait(navegador, Duration.ofSeconds(10));

        espera.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href*='/produto/novo']")
        )).click();

        return new FormularioDeAdicaoDeProdutoPage(navegador);
    }

    public String capturarMensagemApresentada() {

        WebDriverWait espera = new WebDriverWait(navegador, Duration.ofSeconds(10));

        espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".toast.rounded")
        ));

        return navegador.findElement(By.cssSelector(".toast.rounded")).getText();
    }
}
