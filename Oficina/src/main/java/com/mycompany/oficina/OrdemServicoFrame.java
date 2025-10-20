package com.mycompany.oficina;

import com.mycompany.oficina.model.*;
import com.mycompany.oficina.util.Validacao;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrdemServicoFrame extends JFrame {
    private Cliente cliente;
    private Veiculo veiculo;
    private List<Servico> servicos;
    private List<Peca> pecas;
    
   
    private JTextField txtNomeCliente, txtTelefone, txtEmail, txtEndereco;
    private JTextField txtMarca, txtModelo, txtAno, txtPlaca, txtCor;
    private JTextArea txtSintomas;
    private JTextField txtDescServico, txtCustoServico;
    private JTextField txtNomePeca, txtQuantidade, txtPrecoPeca;
    
    private DefaultTableModel modelServicos, modelPecas;
    private JTable tableServicos, tablePecas;
    private JLabel lblTotal;
    
    public OrdemServicoFrame() {
        servicos = new ArrayList<>();
        pecas = new ArrayList<>();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Nova Ordem de Serviço");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        
        JTabbedPane tabbedPane = new JTabbedPane();
        
        
        tabbedPane.addTab("Cliente & Veículo", criarPanelClienteVeiculo());
        
      
        tabbedPane.addTab("Serviços", criarPanelServicos());
        
      
        tabbedPane.addTab("Peças", criarPanelPecas());
        
       
        tabbedPane.addTab("Resumo", criarPanelResumo());
        
        add(tabbedPane, BorderLayout.CENTER);
        
        
        JPanel panelBotoes = new JPanel(new FlowLayout());
        JButton btnGerarOS = new JButton("Gerar Ordem de Serviço");
        JButton btnLimpar = new JButton("Limpar Tudo");
        JButton btnFechar = new JButton("Fechar");
        
        btnGerarOS.addActionListener(e -> gerarOrdemServico());
        btnLimpar.addActionListener(e -> limparTudo());
        btnFechar.addActionListener(e -> dispose());
        
        panelBotoes.add(btnGerarOS);
        panelBotoes.add(btnLimpar);
        panelBotoes.add(btnFechar);
        
        add(panelBotoes, BorderLayout.SOUTH);
    }
    
    private JPanel criarPanelClienteVeiculo() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
       
        JPanel panelCliente = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCliente.setBorder(BorderFactory.createTitledBorder("Dados do Cliente"));
        
        panelCliente.add(new JLabel("Nome:*"));
        txtNomeCliente = new JTextField();
        panelCliente.add(txtNomeCliente);
        
        panelCliente.add(new JLabel("Telefone:*"));
        txtTelefone = new JTextField();
        panelCliente.add(txtTelefone);
        
        panelCliente.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelCliente.add(txtEmail);
        
        panelCliente.add(new JLabel("Endereço:*"));
        txtEndereco = new JTextField();
        panelCliente.add(txtEndereco);
        
       
        JPanel panelVeiculo = new JPanel(new GridLayout(5, 2, 5, 5));
        panelVeiculo.setBorder(BorderFactory.createTitledBorder("Dados do Veículo"));
        
        panelVeiculo.add(new JLabel("Marca:*"));
        txtMarca = new JTextField();
        panelVeiculo.add(txtMarca);
        
        panelVeiculo.add(new JLabel("Modelo:*"));
        txtModelo = new JTextField();
        panelVeiculo.add(txtModelo);
        
        panelVeiculo.add(new JLabel("Ano:*"));
        txtAno = new JTextField();
        panelVeiculo.add(txtAno);
        
        panelVeiculo.add(new JLabel("Placa:*"));
        txtPlaca = new JTextField();
        panelVeiculo.add(txtPlaca);
        
        panelVeiculo.add(new JLabel("Cor:"));
        txtCor = new JTextField();
        panelVeiculo.add(txtCor);
        
        panel.add(panelCliente);
        panel.add(panelVeiculo);
        
        return panel;
    }
    
    private JPanel criarPanelServicos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
      
        JPanel panelSintomas = new JPanel(new BorderLayout());
        panelSintomas.setBorder(BorderFactory.createTitledBorder("Sintomas/Problemas Relatados"));
        txtSintomas = new JTextArea(5, 20);
        txtSintomas.setLineWrap(true);
        panelSintomas.add(new JScrollPane(txtSintomas), BorderLayout.CENTER);
        
       
        JPanel panelServicos = new JPanel(new BorderLayout());
        panelServicos.setBorder(BorderFactory.createTitledBorder("Serviços a Realizar"));
        
       
        modelServicos = new DefaultTableModel(new String[]{"Descrição", "Custo (R$)"}, 0);
        tableServicos = new JTable(modelServicos);
        
       
        JPanel panelAddServico = new JPanel(new GridLayout(1, 3, 5, 5));
        panelAddServico.add(new JLabel("Descrição:"));
        txtDescServico = new JTextField();
        panelAddServico.add(txtDescServico);
        
        panelAddServico.add(new JLabel("Custo:"));
        txtCustoServico = new JTextField();
        panelAddServico.add(txtCustoServico);
        
        JButton btnAddServico = new JButton("Adicionar Serviço");
        btnAddServico.addActionListener(e -> adicionarServico());
        
        JPanel panelBotoesServico = new JPanel(new FlowLayout());
        panelBotoesServico.add(btnAddServico);
        
        panelServicos.add(new JScrollPane(tableServicos), BorderLayout.CENTER);
        panelServicos.add(panelAddServico, BorderLayout.NORTH);
        panelServicos.add(panelBotoesServico, BorderLayout.SOUTH);
        
        panel.add(panelSintomas, BorderLayout.NORTH);
        panel.add(panelServicos, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel criarPanelPecas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
       
        modelPecas = new DefaultTableModel(new String[]{"Peça", "Quantidade", "Preço Unit.", "Subtotal"}, 0);
        tablePecas = new JTable(modelPecas);
        
      
        JPanel panelAddPeca = new JPanel(new GridLayout(2, 3, 5, 5));
        panelAddPeca.add(new JLabel("Nome da Peça:"));
        panelAddPeca.add(new JLabel("Quantidade:"));
        panelAddPeca.add(new JLabel("Preço Unitário:"));
        
        txtNomePeca = new JTextField();
        panelAddPeca.add(txtNomePeca);
        
        txtQuantidade = new JTextField();
        panelAddPeca.add(txtQuantidade);
        
        txtPrecoPeca = new JTextField();
        panelAddPeca.add(txtPrecoPeca);
        
        JButton btnAddPeca = new JButton("Adicionar Peça");
        btnAddPeca.addActionListener(e -> adicionarPeca());
        
        JPanel panelBotoesPeca = new JPanel(new FlowLayout());
        panelBotoesPeca.add(btnAddPeca);
        
        panel.add(new JScrollPane(tablePecas), BorderLayout.CENTER);
        panel.add(panelAddPeca, BorderLayout.NORTH);
        panel.add(panelBotoesPeca, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel criarPanelResumo() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextArea txtResumo = new JTextArea();
        txtResumo.setEditable(false);
        txtResumo.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JButton btnAtualizarResumo = new JButton("Atualizar Resumo");
        btnAtualizarResumo.addActionListener(e -> atualizarResumo(txtResumo));
        
        
        JPanel panelTotal = new JPanel(new FlowLayout());
        panelTotal.add(new JLabel("TOTAL DA ORDEM DE SERVIÇO:"));
        lblTotal = new JLabel("R$ 0,00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(Color.RED);
        panelTotal.add(lblTotal);
        
        panel.add(new JScrollPane(txtResumo), BorderLayout.CENTER);
        panel.add(btnAtualizarResumo, BorderLayout.NORTH);
        panel.add(panelTotal, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void adicionarServico() {
        try {
            Validacao.validarCampoObrigatorio(txtDescServico, "Descrição do Serviço");
            Validacao.validarNumero(txtCustoServico, "Custo do Serviço");
            
            String descricao = txtDescServico.getText().trim();
            double custo = Double.parseDouble(txtCustoServico.getText().trim());
            
            Servico servico = new Servico(descricao, custo);
            servicos.add(servico);
            modelServicos.addRow(new Object[]{descricao, String.format("%.2f", custo)});
            
            txtDescServico.setText("");
            txtCustoServico.setText("");
            txtDescServico.requestFocus();
            
            calcularTotal();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void adicionarPeca() {
        try {
            Validacao.validarCampoObrigatorio(txtNomePeca, "Nome da Peça");
            Validacao.validarQuantidade(txtQuantidade);
            Validacao.validarNumero(txtPrecoPeca, "Preço da Peça");
            
            String nome = txtNomePeca.getText().trim();
            int quantidade = Integer.parseInt(txtQuantidade.getText().trim());
            double preco = Double.parseDouble(txtPrecoPeca.getText().trim());
            
            Peca peca = new Peca(nome, quantidade, preco);
            pecas.add(peca);
            modelPecas.addRow(new Object[]{
                nome, 
                quantidade, 
                String.format("%.2f", preco),
                String.format("%.2f", peca.getSubtotal())
            });
            
            txtNomePeca.setText("");
            txtQuantidade.setText("");
            txtPrecoPeca.setText("");
            txtNomePeca.requestFocus();
            
            calcularTotal();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void calcularTotal() {
        double total = 0;
        
        for (Servico servico : servicos) {
            total += servico.getCusto();
        }
        
        for (Peca peca : pecas) {
            total += peca.getSubtotal();
        }
        
        lblTotal.setText(String.format("R$ %.2f", total));
    }
    
    private void atualizarResumo(JTextArea txtResumo) {
        try {
            validarDadosBasicos();
            
            StringBuilder resumo = new StringBuilder();
            resumo.append("=============================================\n");
            resumo.append("          ORDEM DE SERVIÇO - OFICINA\n");
            resumo.append("=============================================\n");
            resumo.append("Data: ").append(new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date())).append("\n\n");
            
          
            resumo.append("CLIENTE:\n");
            resumo.append("Nome: ").append(txtNomeCliente.getText()).append("\n");
            resumo.append("Telefone: ").append(txtTelefone.getText()).append("\n");
            resumo.append("Email: ").append(txtEmail.getText()).append("\n");
            resumo.append("Endereço: ").append(txtEndereco.getText()).append("\n\n");
            
          
            resumo.append("VEÍCULO:\n");
            resumo.append("Marca/Modelo: ").append(txtMarca.getText()).append(" ").append(txtModelo.getText()).append("\n");
            resumo.append("Ano: ").append(txtAno.getText()).append(" | Placa: ").append(txtPlaca.getText()).append("\n");
            resumo.append("Cor: ").append(txtCor.getText()).append("\n\n");
            
          
            resumo.append("SINTOMAS/PROBLEMAS RELATADOS:\n");
            resumo.append(txtSintomas.getText()).append("\n\n");
            
           
            resumo.append("SERVIÇOS A REALIZAR:\n");
            for (int i = 0; i < servicos.size(); i++) {
                Servico s = servicos.get(i);
                resumo.append(String.format("%d. %s - R$ %.2f\n", i+1, s.getDescricao(), s.getCusto()));
            }
            resumo.append("\n");
            
           
            resumo.append("PEÇAS UTILIZADAS:\n");
            for (int i = 0; i < pecas.size(); i++) {
                Peca p = pecas.get(i);
                resumo.append(String.format("%d. %s - %d x R$ %.2f = R$ %.2f\n", 
                    i+1, p.getNome(), p.getQuantidade(), p.getPrecoUnitario(), p.getSubtotal()));
            }
            resumo.append("\n");
            
           
            resumo.append("=============================================\n");
            double totalServicos = servicos.stream().mapToDouble(Servico::getCusto).sum();
            double totalPecas = pecas.stream().mapToDouble(Peca::getSubtotal).sum();
            double totalGeral = totalServicos + totalPecas;
            
            resumo.append(String.format("TOTAL SERVIÇOS: R$ %.2f\n", totalServicos));
            resumo.append(String.format("TOTAL PEÇAS: R$ %.2f\n", totalPecas));
            resumo.append(String.format("TOTAL GERAL: R$ %.2f\n", totalGeral));
            resumo.append("=============================================\n");
            
            txtResumo.setText(resumo.toString());
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void validarDadosBasicos() {
        Validacao.validarCampoObrigatorio(txtNomeCliente, "Nome do Cliente");
        Validacao.validarCampoObrigatorio(txtTelefone, "Telefone");
        Validacao.validarCampoObrigatorio(txtEndereco, "Endereço");
        Validacao.validarCampoObrigatorio(txtMarca, "Marca do Veículo");
        Validacao.validarCampoObrigatorio(txtModelo, "Modelo do Veículo");
        Validacao.validarCampoObrigatorio(txtAno, "Ano do Veículo");
        Validacao.validarCampoObrigatorio(txtPlaca, "Placa do Veículo");
        Validacao.validarAno(txtAno);
        Validacao.validarPlaca(txtPlaca.getText().trim());
        Validacao.validarEmail(txtEmail.getText().trim());
        
        if (servicos.isEmpty() && pecas.isEmpty()) {
            throw new IllegalArgumentException("Adicione pelo menos um serviço ou peça!");
        }
    }
    
    private void gerarOrdemServico() {
        try {
            validarDadosBasicos();
            
            
            cliente = new Cliente(
                txtNomeCliente.getText().trim(),
                txtTelefone.getText().trim(),
                txtEmail.getText().trim(),
                txtEndereco.getText().trim()
            );
            
            veiculo = new Veiculo(
                txtMarca.getText().trim(),
                txtModelo.getText().trim(),
                Integer.parseInt(txtAno.getText().trim()),
                txtPlaca.getText().trim(),
                txtCor.getText().trim()
            );
            
          
            double totalServicos = servicos.stream().mapToDouble(Servico::getCusto).sum();
            double totalPecas = pecas.stream().mapToDouble(Peca::getSubtotal).sum();
            double totalGeral = totalServicos + totalPecas;
            
           
            StringBuilder mensagem = new StringBuilder();
            mensagem.append("ORDEM DE SERVIÇO GERADA COM SUCESSO!\n\n");
            mensagem.append("Cliente: ").append(cliente.getNome()).append("\n");
            mensagem.append("Veículo: ").append(veiculo.getMarca()).append(" ").append(veiculo.getModelo()).append("\n");
            mensagem.append("Placa: ").append(veiculo.getPlaca()).append("\n");
            mensagem.append("Total de Serviços: R$ ").append(String.format("%.2f", totalServicos)).append("\n");
            mensagem.append("Total de Peças: R$ ").append(String.format("%.2f", totalPecas)).append("\n");
            mensagem.append("TOTAL GERAL: R$ ").append(String.format("%.2f", totalGeral)).append("\n\n");
            mensagem.append("Ordem de Serviço pronta para entrega ao cliente!");
            
            JOptionPane.showMessageDialog(this, mensagem.toString(), "Ordem de Serviço Gerada", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao gerar ordem de serviço: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limparTudo() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Deseja limpar todos os dados?", "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            
            txtNomeCliente.setText("");
            txtTelefone.setText("");
            txtEmail.setText("");
            txtEndereco.setText("");
            txtMarca.setText("");
            txtModelo.setText("");
            txtAno.setText("");
            txtPlaca.setText("");
            txtCor.setText("");
            txtSintomas.setText("");
            
           
            servicos.clear();
            pecas.clear();
            modelServicos.setRowCount(0);
            modelPecas.setRowCount(0);
            
           
            lblTotal.setText("R$ 0,00");
            
            JOptionPane.showMessageDialog(this, "Todos os dados foram limpos!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}