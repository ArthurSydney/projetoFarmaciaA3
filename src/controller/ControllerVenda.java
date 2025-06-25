package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

import connection.ConexaoMySQL;
import model.Venda;
import model.ItemVenda;

public class ControllerVenda {
//    Adicona uma venda.
    public void adicionarVenda(Venda v) {

        Connection conn = ConexaoMySQL.getInstance();

        String sql = "INSERT INTO Venda (dataVenda, itens, valorTotal) VALUES (?, ?, ?)";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            LocalDate dataVenda = LocalDate.now();
            stmt.setDate(1, java.sql.Date.valueOf(dataVenda));
            stmt.setString(2, gerarResumoItens(v.getItens()));
            stmt.setDouble(3, v.getTotal());
            stmt.executeUpdate();
            System.out.println("Venda registrada com sucesso.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
//    Remover uma venda.
    public static  void removerVenda(int idVenda) {

        Connection conn = ConexaoMySQL.getInstance();

        String sql = "DELETE FROM Venda WHERE idVenda = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idVenda);
            stmt.execute();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
//    Listar todas as vendas.
    public List<Venda> listarVendas() {
        List<Venda> vendas = new ArrayList<>();
        Connection conn = ConexaoMySQL.getInstance();

        String sql = "SELECT * FROM Venda ORDER BY DataVenda ASC";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Venda v = new Venda();
                v.setIdVenda(rs.getInt("idVenda"));
                v.setDataVenda(rs.getDate("dataVenda").toLocalDate());
                v.setItensResumo(rs.getString("itens"));
                v.setValorTotal(rs.getDouble("valorTotal"));
                vendas.add(v);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return vendas;
    }
//    Gerar um resumo de itens.
    public String gerarResumoItens(List<ItemVenda> itens) {
        if (itens == null || itens.isEmpty()) {
            return "Nenhum item no carrinho.";
        }

        StringBuilder resumo = new StringBuilder();
        for (ItemVenda item : itens) {
            resumo.append(item.getMedicamento().getNomeComercial())
                    .append(" x")
                    .append(item.getQuantidade())
                    .append(" - R$ ")
                    .append(item.getSubtotal())
                    .append("\n");
        }
        return resumo.toString();
    }
}
