package br.com.deckmaster.dao;

import br.com.deckmaster.factory.ConnectionFactory;
import br.com.deckmaster.model.ItemCarrinho;
import java.sql.*;
import java.util.List;

public class VendaDAO {

    public void finalizarVenda(int idCliente, List<ItemCarrinho> carrinho, double valorTotal) throws SQLException {
        String sqlVenda = "INSERT INTO vendas (id_cliente, valor_total) VALUES (?, ?)";
        String sqlItem = "INSERT INTO itens_venda (id_venda, id_produto, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";
        String sqlEstoque = "UPDATE produtos SET quantidade_estoque = quantidade_estoque - ? WHERE id = ?";

        Connection conn = null;

        try {
            conn = ConnectionFactory.getConnection();
            conn.setAutoCommit(false);
       int idVenda = -1;
       try (PreparedStatement stmtVenda = conn.prepareStatement(sqlVenda, Statement.RETURN_GENERATED_KEYS)) {
       stmtVenda.setInt(1, idCliente);
       stmtVenda.setDouble(2, valorTotal);
       stmtVenda.executeUpdate();

                try (ResultSet rs = stmtVenda.getGeneratedKeys()) {
                    if (rs.next()) { idVenda = rs.getInt(1); }
                }
            }

           
      try (PreparedStatement stmtItem = conn.prepareStatement(sqlItem);
                 PreparedStatement stmtEstoque = conn.prepareStatement(sqlEstoque)) {

                for (ItemCarrinho item : carrinho) {
                   
                    stmtItem.setInt(1, idVenda);
                    stmtItem.setInt(2, item.getProduto().getId());
                    stmtItem.setInt(3, item.getQuantidade());
                    stmtItem.setDouble(4, item.getProduto().getPreco());
                    stmtItem.addBatch();

                    
        stmtEstoque.setInt(1, item.getQuantidade());
         stmtEstoque.setInt(2, item.getProduto().getId());
                    stmtEstoque.addBatch();
                }

               
                stmtItem.executeBatch();
                stmtEstoque.executeBatch();
            }

           
            conn.commit();

        } catch (SQLException e) {
            
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
}
