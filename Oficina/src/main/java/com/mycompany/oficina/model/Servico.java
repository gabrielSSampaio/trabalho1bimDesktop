package com.mycompany.oficina.model;

public class Servico {
    private String descricao;
    private double custo;
    
    public Servico() {
    }
    
    public Servico(String descricao, double custo) {
        this.descricao = descricao;
        this.custo = custo;
    }
    
  
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public double getCusto() { return custo; }
    public void setCusto(double custo) { this.custo = custo; }
    
    @Override
    public String toString() {
        return descricao + " - R$ " + String.format("%.2f", custo);
    }
}