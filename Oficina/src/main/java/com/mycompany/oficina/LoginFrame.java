package com.mycompany.oficina;

import com.mycompany.oficina.util.Validacao;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtSenha;
    
    public LoginFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Sistema Oficina - Login - ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 250);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
      
        JLabel lblTitulo = new JLabel("Login do Sistema", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);
        
       
        JLabel lblUsuario = new JLabel("Usuário:");
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(lblUsuario, gbc);
        
        txtUsuario = new JTextField(20);
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(txtUsuario, gbc);
        
     
        JLabel lblSenha = new JLabel("Senha:");
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblSenha, gbc);
        
        txtSenha = new JPasswordField(20);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(txtSenha, gbc);
        
       
        JPanel panelBotoes = new JPanel(new FlowLayout());
        JButton btnLogin = new JButton("Entrar");
        JButton btnCancelar = new JButton("Cancelar");
        
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fazerLogin();
            }
        });
        
        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        panelBotoes.add(btnLogin);
        panelBotoes.add(btnCancelar);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(panelBotoes, gbc);
        
        
        JLabel lblCredenciais = new JLabel("Usuário: admin | Senha: 123", JLabel.CENTER);
        lblCredenciais.setFont(new Font("Arial", Font.ITALIC, 10));
        gbc.gridy = 4;
        panel.add(lblCredenciais, gbc);
        
        add(panel);
    }
    
    private void fazerLogin() {
        try {
            String usuario = txtUsuario.getText().trim();
            String senha = new String(txtSenha.getPassword());
            
          
            if (usuario.isEmpty()) {
                throw new IllegalArgumentException("Por favor, informe o usuário!");
            }
            
            if (senha.isEmpty()) {
                throw new IllegalArgumentException("Por favor, informe a senha!");
            }
            
          
            if (usuario.equals("admin") && senha.equals("123")) {
                JOptionPane.showMessageDialog(this, "Login realizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
                new MainFrame().setVisible(true);
            } else {
                throw new IllegalArgumentException("Usuário ou senha inválidos!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            txtSenha.setText("");
            txtUsuario.requestFocus();
        }
    }
}