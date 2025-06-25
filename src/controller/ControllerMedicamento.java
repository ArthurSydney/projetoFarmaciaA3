package controller;

import connection.ConexaoMySQL;
import model.Medicamento;

import java.sql.Connection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ControllerMedicamento {
//    Adiciona medicamento ao banco.
    public void adicionarMedicamento(Medicamento m) {

        Connection conn = ConexaoMySQL.getInstance();

        try {
            String sql = "INSERT INTO projeto_farmacia.Medicamento (nomeComercial, principioAtivo, fabricante, formato," +
                    "tarja, numeroLote, valorCusto, precoVenda, quantidadeEstoque, estoqueMinimo, dataValidade)" +
                    "VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, m.getNomeComercial());
            stmt.setString(2, m.getPrincipioAtivo());
            stmt.setString(3, m.getFabricante());
            stmt.setString(4, m.getFormato());
            stmt.setString(5, m.getTarja());
            stmt.setString(6, m.getNumeroLote());
            stmt.setDouble(7, m.getValorCusto());
            stmt.setDouble(8, m.getPrecoVenda());
            stmt.setInt(9, m.getQuantidadeEstoque());
            stmt.setInt(10, m.getEstoqueMinimo());
            stmt.setDate(11, Date.valueOf(m.getDataValidade()));
            stmt.execute();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    //Atualiza medicamento no banco.
    public static void atualizarMedicamento(Medicamento m) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE projeto_farmacia.Medicamento SET nomeComercial = ?, principioAtivo = ?," +
                    "fabricante = ?, formato = ?, tarja = ?, numeroLote = ?, valorCusto = ?," +
                    "precoVenda = ?, quantidadeEstoque = ?, estoqueMinimo = ?, dataValidade = ?" +
                    "WHERE idMedicamento = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, m.getNomeComercial());
            stmt.setString(2, m.getPrincipioAtivo());
            stmt.setString(3, m.getFabricante());
            stmt.setString(4, m.getFormato());
            stmt.setString(5, m.getTarja());
            stmt.setString(6, m.getNumeroLote());
            stmt.setDouble(7, m.getValorCusto());
            stmt.setDouble(8, m.getPrecoVenda());
            stmt.setInt(9, m.getQuantidadeEstoque());
            stmt.setInt(10, m.getEstoqueMinimo());
            stmt.setDate(11, Date.valueOf(m.getDataValidade())); // LocalDate
            stmt.setInt(12, m.getIdMedicamento()); // condição WHERE
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    Lista todos medicamentos.
    public List<Medicamento> listarMedicamentos() {
        Connection conn = ConexaoMySQL.getInstance();
        List<Medicamento> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM projeto_farmacia.Medicamento ORDER BY nomeComercial ASC";
            Statement stmt = conn.createStatement();
            ResultSet resultados = stmt.executeQuery(sql);
            while (resultados.next()) {
                Medicamento m = new Medicamento();
                m.setIdMedicamento(resultados.getInt("idMedicamento"));
                m.setNomeComercial(resultados.getString("nomeComercial"));
                m.setPrincipioAtivo(resultados.getString("principioAtivo"));
                m.setFabricante(resultados.getString("fabricante"));
                m.setFormato(resultados.getString("formato"));
                m.setTarja(resultados.getString("tarja"));
                m.setNumeroLote(resultados.getString("numeroLote"));
                m.setValorCusto(resultados.getDouble("valorCusto"));
                m.setPrecoVenda(resultados.getDouble("precoVenda"));
                m.setQuantidadeEstoque(resultados.getInt("quantidadeEstoque"));
                m.setEstoqueMinimo(resultados.getInt("estoqueMinimo"));
                m.setDataValidade(resultados.getDate("dataValidade").toLocalDate()); // converte java.sql.Date para LocalDate
                lista.add(m);
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

//    Remove um medicamento
    public void removerMedicamento(Medicamento m) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "DELETE FROM projeto_farmacia.Medicamento WHERE idMedicamento = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, m.getIdMedicamento());
            stmt.execute();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
