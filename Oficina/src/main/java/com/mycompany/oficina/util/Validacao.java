package com.mycompany.oficina.util;

import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JTextArea;

public class Validacao {
    
    public static boolean validarCampoObrigatorio(JTextField campo, String nomeCampo) {
        if (campo.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("O campo '" + nomeCampo + "' é obrigatório!");
        }
        return true;
    }
    
    public static boolean validarNumero(JTextField campo, String nomeCampo) {
        try {
            Double.parseDouble(campo.getText().trim());
            return true;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("O campo '" + nomeCampo + "' deve ser um número válido!");
        }
    }
    
    public static boolean validarAno(JTextField campo) {
        try {
            int ano = Integer.parseInt(campo.getText().trim());
            if (ano < 1900 || ano > 2030) {
                throw new IllegalArgumentException("Ano do veículo deve estar entre 1900 e 2030!");
            }
            return true;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ano do veículo deve ser um número válido!");
        }
    }
    
    public static boolean validarQuantidade(JTextField campo) {
        try {
            int quantidade = Integer.parseInt(campo.getText().trim());
            if (quantidade <= 0) {
                throw new IllegalArgumentException("Quantidade deve ser maior que zero!");
            }
            return true;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Quantidade deve ser um número inteiro válido!");
        }
    }
    
    public static boolean validarPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("Placa do veículo é obrigatória!");
        }
      
        if (!placa.matches("[A-Z]{3}-?\\d[A-Z]\\d{2}|[A-Z]{3}-?\\d{4}")) {
            throw new IllegalArgumentException("Formato de placa inválido! Use: AAA-0000 ou AAA0A00");
        }
        return true;
    }
    
    public static boolean validarEmail(String email) {
        if (email != null && !email.trim().isEmpty()) {
            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                throw new IllegalArgumentException("Formato de e-mail inválido!");
            }
        }
        return true;
    }
}