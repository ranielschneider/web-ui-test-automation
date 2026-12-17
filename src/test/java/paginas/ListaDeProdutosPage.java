package paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ListaDeProdutosPage {
    private WebDriver navegador;

    public ListaDeProdutosPage(WebDriver navegador){
        this.navegador = navegador;
    }

    public FormularioDeAdicaoDeProdutoPage acessarFormularioDeAdicaoNovoProduto(){
        navegador.findElement(By.cssSelector("a[href*='/produto/novo']")).click();

        return new FormularioDeAdicaoDeProdutoPage(navegador);
    }
}
