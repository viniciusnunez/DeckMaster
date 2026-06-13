package br.com.deckmaster.dao;

import br.com.deckmaster.factory.ConnectionFactory;
import br.com.deckmaster.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // Cliente
    public void cadastrar(Cliente cliente) throws SQLException {
    String sql = "INSERT INTO clientes (nome, email, telefone) VALUES (?, ?, ?)";
    try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.setString(3, cliente.getTelefone());
            stmt.executeUpdate();
        }
    }

    // Listar Clientes
  public List<Cliente> listarTodos() throws SQLException {
     String sql = "SELECT * FROM clientes";
   List<Cliente> lista = new ArrayList<>();
    try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
      while (rs.next()) {
         Cliente c = new Cliente(
                    rs.getInt("id"),
          rs.getString("nome"),
                    rs.getString("email"),
           rs.getString("telefone")
                );
                lista.add(c);
            }
        }
        return lista;
    }
}
