package br.com.deckmaster.dao;

import br.com.deckmaster.factory.ConnectionFactory;
import br.com.deckmaster.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    // CREATE 
    public void cadastrar(Produto produto) throws SQLException {
        String sql = "INSERT INTO produtos (nome, colecao, preco, quantidade_estoque) VALUES (?, ?, ?, ?)";
            try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
   stmt.setString(1, produto.getNome());
   stmt.setString(2, produto.getColecao());
            stmt.setDouble(3, produto.getPreco());
    stmt.setInt(4, produto.getQuantidadeEstoque());
            
    stmt.executeUpdate();
        }
    }

    // READ
    public List<Produto> buscarPorNomeOuColecao(String busca) throws SQLException {
        String sql = "SELECT * FROM produtos WHERE nome LIKE ? OR colecao LIKE ?";
        List<Produto> lista = new ArrayList<>();
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + busca + "%");
            stmt.setString(2, "%" + busca + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                
                while (rs.next()) {
                    Produto p = new Produto();
  p.setNome(rs.getString("nome"));
                    p.setColecao(rs.getString("colecao"));
       p.setPreco(rs.getDouble("preco"));
         p.setQuantidadeEstoque(rs.getInt("quantidade_estoque"));
     lista.add(p);
                }
            }
        }
        return lista;
    }

    //UPDATE
    public void atualizar(Produto produto) throws SQLException {
        String sql = "UPDATE produtos SET nome = ?, colecao = ?, preco = ?, quantidade_estoque = ? WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
 stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getColecao());
    stmt.setDouble(3, produto.getPreco());
            stmt.setInt(4, produto.getQuantidadeEstoque());
     stmt.setInt(5, produto.getId()); // Diz qual é o ID do produto que será alterado
            
            stmt.executeUpdate();
        }
    }

    // DELETE 
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM produtos WHERE id = ?";
        
       try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
  stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}