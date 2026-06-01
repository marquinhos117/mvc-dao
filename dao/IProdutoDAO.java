package com.ecommerce.dao;
import com.ecommerce.model.Produto;
import java.util.List;

public interface IProdutoDAO {
    void salvar(Produto produto);
    Produto buscarPorId(int id);
    void atualizarEstoque(int id, int novaQtd);
    List<Produto> listarTodos();
}
