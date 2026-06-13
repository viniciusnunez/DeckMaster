package br.com.deckmaster.view;

import br.com.deckmaster.dao.ClienteDAO;
import br.com.deckmaster.model.Cliente;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class TelaClientes extends JFrame {
    private JTextField txtNome, txtEmail, txtTelefone;

    public TelaClientes() {
        setTitle("DeckMaster - Cadastro de Clientes");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(4, 2, 10, 10));

        painel.add(new JLabel(" Nome:"));
        txtNome = new JTextField(); painel.add(txtNome);

        painel.add(new JLabel(" Email:"));
        txtEmail = new JTextField(); painel.add(txtEmail);

        painel.add(new JLabel(" Telefone:"));
        txtTelefone = new JTextField(); painel.add(txtTelefone);

        JButton btnSalvar = new JButton("Salvar Cliente");
        painel.add(btnSalvar);
        add(painel);

        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Cliente c = new Cliente();
           c.setNome(txtNome.getText());
                    c.setEmail(txtEmail.getText());
           c.setTelefone(txtTelefone.getText());

                    ClienteDAO dao = new ClienteDAO();
                    dao.cadastrar(c);

                    JOptionPane.showMessageDialog(null, "Cliente cadastrado no MySQL!");
                    txtNome.setText(""); txtEmail.setText(""); txtTelefone.setText("");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao salvar cliente: " + ex.getMessage());
                }
            }
        });
    }
}
