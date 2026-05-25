package br.com.dsouza;

import org.junit.Test;

import br.com.dsouza.dao.IProdutoDAO;
import br.com.dsouza.dao.ProdutoDAO;
import br.com.dsouza.domain.Produto;

public class ProdutoTest {

    @Test
    public void cadastrarProdutoTest() {

        IProdutoDAO dao = new ProdutoDAO();

        Produto produto = new Produto();

        produto.setNome("Notebook");
        produto.setPreco(3500.0);

        dao.cadastrar(produto);

        System.out.println("Produto cadastrado com sucesso!");
    }
}