package com.ecommerce.model;

public class Cliente {
    private int id;
    private String nome;
    private double saldo;
    private boolean isVip;

    public Cliente(int id, String nome, double saldo, boolean isVip) {
        this.id = id;
        this.nome = nome;
        this.saldo = saldo;
        this.isVip = isVip;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public boolean isVip() { return isVip; }
}
