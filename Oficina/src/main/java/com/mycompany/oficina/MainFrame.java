package com.mycompany.oficina;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    public MainFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Sistema de Oficina Mecânica");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
      
        JMenuBar menuBar = new JMenuBar();
        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem itemNovaOS = new JMenuItem("Nova Ordem de Serviço");
        JMenuItem itemSair = new JMenuItem("Sair");
        
        itemNovaOS.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new OrdemServicoFrame().setVisible(true);
            }
        });
        
        itemSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        menuArquivo.add(itemNovaOS);
        menuArquivo.addSeparator();
        menuArquivo.add(itemSair);
        menuBar.add(menuArquivo);
        setJMenuBar(menuBar);
        
        
        JLabel lblBemVindo = new JLabel("Bem-vindo ao Sistema de Oficina Mecânica", JLabel.CENTER);
        lblBemVindo.setFont(new Font("Arial", Font.BOLD, 24));
        lblBemVindo.setForeground(Color.BLUE);
        
        JButton btnNovaOS = new JButton("Nova Ordem de Serviço");
        btnNovaOS.setFont(new Font("Arial", Font.BOLD, 16));
        btnNovaOS.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new OrdemServicoFrame().setVisible(true);
            }
        });
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        panel.add(lblBemVindo, BorderLayout.CENTER);
        panel.add(btnNovaOS, BorderLayout.SOUTH);
        
        add(panel);
    }
}