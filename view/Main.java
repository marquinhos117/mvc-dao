package com.ecommerce.view;
import com.ecommerce.controller.LojaController;
import com.ecommerce.model.Cliente;

public class Main {
    public static void main(String[] args) {
        LojaController sistema = new LojaController();

        System.out.println("--- testando o sistema ---");

        // criando uns clientes aqui pra testar
        Cliente c1 = new Cliente(1, "Joaozinho", 1000.0, false);
        Cliente c2 = new Cliente(2, "Maria Rica", 5000.0, true);

        System.out.println("teste 1: compra normal q vai dar erro de saldo");
        System.out.println(sistema.realizarPedido(c1, 101, 1));

        System.out.println("\nteste 2: maria comprando 2 monitores com desconto");
        System.out.println(sistema.realizarPedido(c2, 101, 2));

        // testar falta de estoque
        System.out.println("\nteste 3: estourando o estoque");
        System.out.println(sistema.realizarPedido(c2, 102, 100));

        sistema.imprimirEstoque();
    }
}
