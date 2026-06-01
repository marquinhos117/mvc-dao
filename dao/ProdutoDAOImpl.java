package com.ecommerce.dao;
import com.ecommerce.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAOImpl implements IProdutoDAO {
    private List<Produto> bancoEmMemoria = new ArrayList<>();

    @Override
    public void salvar(Produto produto) {
        bancoEmMemoria.add(produto);
    }

    @Override
    public Produto buscarPorId(int id) {
        for (Produto p : bancoEmMemoria) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public void atualizarEstoque(int id, int novaQtd) {
        Produto p = buscarPorId(id);
        if (p != null) p.setEstoque(novaQtd);
    }

    @Override
    public List<Produto> listarTodos() {
        return bancoEmMemoria;
    }
}
