package com.ecommerce.bo;
import com.ecommerce.dao.IProdutoDAO;
import com.ecommerce.model.Cliente;
import com.ecommerce.model.Produto;

public class PedidoBO {
    private IProdutoDAO produtoDAO;

    public PedidoBO(IProdutoDAO produtoDAO) {
        this.produtoDAO = produtoDAO;
    }

    public String processarVenda(Cliente cliente, int produtoId, int quantidade) throws Exception {
        Produto produto = produtoDAO.buscarPorId(produtoId);

        if (produto == null) {
            throw new Exception("produto nao existe");
        }

        if (produto.getEstoque() < quantidade) {
            throw new Exception("sem estoque");
        }

        double valorTotal = produto.getPreco() * quantidade;
        if (cliente.isVip()) {
            System.out.println("desconto vip!");
            valorTotal *= 0.85;
        }

        if (cliente.getSaldo() < valorTotal) {
            throw new Exception("cliente sem saldo");
        }

        cliente.setSaldo(cliente.getSaldo() - valorTotal);
        produtoDAO.atualizarEstoque(produtoId, produto.getEstoque() - quantidade);

        return String.format("venda ok. total: R$ %.2f", valorTotal);
    }
}
