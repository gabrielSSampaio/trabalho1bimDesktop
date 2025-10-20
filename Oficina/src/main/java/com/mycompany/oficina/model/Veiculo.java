package com.mycompany.oficina.model;

public class Veiculo {
    private String marca;
    private String modelo;
    private int ano;
    private String placa;
    private String cor;
    
    public Veiculo() {
    }
    
    public Veiculo(String marca, String modelo, int ano, String placa, String cor) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.placa = placa;
        this.cor = cor;
    }
    
  
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
    
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    
    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }
    
    @Override
    public String toString() {
        return marca + " " + modelo + " (" + ano + ") - " + placa;
    }
}