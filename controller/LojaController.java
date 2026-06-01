package com.ecommerce.controller;
import com.ecommerce.bo.PedidoBO;
import com.ecommerce.dao.IProdutoDAO;
import com.ecommerce.dao.ProdutoDAOImpl;
import com.ecommerce.model.Cliente;
import com.ecommerce.model.Produto;

public class LojaController {
    private IProdutoDAO dao;
    private PedidoBO bo;

    public LojaController() {
        this.dao = new ProdutoDAOImpl();
        this.bo = new PedidoBO(dao);
        
        dao.salvar(new Produto(101, "Monitor 4K", 2500.0, 10));
        dao.salvar(new Produto(102, "Teclado Mecânico", 500.0, 50));
    }

    public String realizarPedido(Cliente cliente, int produtoId, int qtd) {
        try {
            return bo.processarVenda(cliente, produtoId, qtd);
        } catch (Exception e) {
            return "deu erro: " + e.getMessage();
        }
    }

    public void imprimirEstoque() {
        System.out.println("\nestoque atual:");
        for (Produto p : dao.listarTodos()) {
            System.out.println(p.getId() + " - " + p.getNome() + " (qtd: " + p.getEstoque() + ")");
        }
    }
}
