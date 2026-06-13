package br.com.deckmaster.view;

import br.com.deckmaster.dao.VendaDAO;
import br.com.deckmaster.model.ItemCarrinho;
import br.com.deckmaster.model.Produto;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TelaVendas extends JFrame {
    private JTextField txtIdCliente, txtIdProduto, txtQuantidade;
    private List<ItemCarrinho> carrinho = new ArrayList<>();

    public TelaVendas() {
        // Configurações da Janela
        setTitle("DeckMaster - Módulo de Vendas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(6, 2, 10, 10));
        painel.add(new JLabel(" ID do Cliente:"));
        txtIdCliente = new JTextField(); 
        painel.add(txtIdCliente);

        painel.add(new JLabel(" ID do Produto:"));
        txtIdProduto = new JTextField(); 
        painel.add(txtIdProduto);

        painel.add(new JLabel(" Quantidade:"));
        txtQuantidade = new JTextField(); 
        painel.add(txtQuantidade);
        JButton btnAdicionar = new JButton("Adicionar ao Carrinho");
        JButton btnVerCarrinho = new JButton("Ver Carrinho");
        JButton btnLimparCarrinho = new JButton("Limpar Carrinho");
        JButton btnFinalizar = new JButton("Finalizar Venda (MySQL)");
 // Adicionando os botões no painel
        painel.add(btnAdicionar);
        painel.add(btnVerCarrinho);
        painel.add(btnLimparCarrinho);
        painel.add(btnFinalizar);

        add(painel);

        
        btnAdicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int idProd = Integer.parseInt(txtIdProduto.getText());
                    int qtd = Integer.parseInt(txtQuantidade.getText());

                    
                    Produto p = new Produto();
                    p.setId(idProd);
                    p.setPreco(5.00);

                    carrinho.add(new ItemCarrinho(p, qtd));
                    JOptionPane.showMessageDialog(null, "Item adicionado ao carrinho virtual!");
                    
                   
                    txtIdProduto.setText("");
                    txtQuantidade.setText("");
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Por favor, digite números válidos para ID do Produto e Quantidade.");
                }
            }
        });

        // VER CARRINHO
        btnVerCarrinho.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (carrinho.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "O carrinho está vazio!");
                    return;
                }

                
                StringBuilder sb = new StringBuilder();
                sb.append("--- ITENS NO CARRINHO ---\n");
                double totalProvisorio = 0;
                
                for (ItemCarrinho item : carrinho) {
                    sb.append("Produto ID: ").append(item.getProduto().getId())
                      .append(" | Qtd: ").append(item.getQuantidade())
                      .append(" | Subtotal: R$ ").append(item.getSubtotal()).append("\n");
                    totalProvisorio += item.getSubtotal();
                }
                sb.append("\nTotal atual: R$ ").append(totalProvisorio);

                JOptionPane.showMessageDialog(null, sb.toString(), "Carrinho Virtual", JOptionPane.INFORMATION_MESSAGE);
            }
        });

       
        btnLimparCarrinho.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (carrinho.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "O carrinho já está vazio.");
                } else {
                    carrinho.clear();
                    JOptionPane.showMessageDialog(null, "Todos os itens foram removidos do carrinho!");
                }
            }
        });

        
        btnFinalizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (carrinho.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Erro: Não é possível finalizar uma venda sem itens no carrinho!");
                    return;
                }
                
                try {
                    int idCli = Integer.parseInt(txtIdCliente.getText());
                    
                   
                    double total = 0;
                    for (ItemCarrinho item : carrinho) { 
                        total += item.getSubtotal(); 
                    }

                   
                    VendaDAO vendaDao = new VendaDAO();
                    vendaDao.finalizarVenda(idCli, carrinho, total);

                    JOptionPane.showMessageDialog(null, "Venda efetuada com sucesso! O estoque foi atualizado no MySQL.");
                    
                    // Limpa tudo após 
                    txtIdCliente.setText("");
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Por favor, insira um ID de Cliente válido.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao finalizar venda: " + ex.getMessage());
                }
            }
        });
    }
}}