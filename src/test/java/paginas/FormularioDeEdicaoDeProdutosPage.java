package paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormularioDeEdicaoDeProdutosPage {

    private WebDriver navegador;

    public FormularioDeEdicaoDeProdutosPage(WebDriver navegador) {
        this.navegador = navegador;
    }

    public String capturarMensagemApresentada() {

        WebDriverWait espera = new WebDriverWait(navegador, Duration.ofSeconds(10));

        espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".toast.rounded")
        ));

        return navegador.findElement(By.cssSelector(".toast.rounded")).getText();
    }
}