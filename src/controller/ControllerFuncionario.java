package controller;

import java.sql.Connection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connection.ConexaoMySQL;
import model.Funcionario;

public class ControllerFuncionario {
    //Adiciona funcionario ao banco.
    public void adicionarFuncionario(Funcionario f){

        Connection conn = ConexaoMySQL.getInstance();

        try {
            String sql = "INSERT INTO projeto_farmacia.Funcionario (cpfFuncionario, nomeCompleto, genero, email," +
                    "salario, diasTrabalhados, numeroCRF, isAdministrador) VALUES(?,?,?,?,?,?,?,?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, f.getCpfFuncionario());
            stmt.setString(2, f.getNomeCompleto());
            stmt.setString(3, f.getGenero());
            stmt.setString(4, f.getEmail());
            stmt.setDouble(5, f.getSalario());
            stmt.setInt(6, f.getDiasTrabalhados());
            stmt.setString(7, f.getNumerocrf());
            stmt.setBoolean(8, f.getIsAdministrador());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //Atualiza funcionario no banco.
    public void atualizarFuncionario(Funcionario f){
        Connection conn = ConexaoMySQL.getInstance();

        try{
            String sql = "UPDATE projeto_farmacia.Funcionario SET cpfFuncionario = ?, nomeCompleto = ?, genero = ?, email = ?, salario = ?," +
                    "diasTrabalhados = ?, numeroCRF = ?, isAdministrador = ? WHERE idFuncionario = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, f.getCpfFuncionario());
            stmt.setString(2, f.getNomeCompleto());
            stmt.setString(3, f.getGenero());
            stmt.setString(4, f.getEmail());
            stmt.setDouble(5, f.getSalario());
            stmt.setInt(6, f.getDiasTrabalhados());
            stmt.setString(7, f.getNumerocrf());
            stmt.setBoolean(8, f.getIsAdministrador());
            stmt.setInt(9, f.getIdFuncionario());
            stmt.execute();
            stmt.close();
            conn.close();
        } catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

//    Lista todos funcionarios.
    public static List<Funcionario> listarFuncionarios(){
        Connection conn = ConexaoMySQL.getInstance();
        List<Funcionario> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM projeto_farmacia.Funcionario ORDER BY nomeCompleto ASC";
            Statement stmt = conn.createStatement();
            ResultSet resultados = stmt.executeQuery(sql);
            while(resultados.next()) {
                int idFuncionario = resultados.getInt("idFuncionario");
                String cpfFuncionario = resultados.getString("cpfFuncionario");
                String nomeCompleto = resultados.getString("nomeCompleto");
                String genero = resultados.getString("genero");
                String  email = resultados.getString("email");
                double  salario = resultados.getDouble("salario");
                int diasTrabalhados = resultados.getInt("diasTrabalhados");
                String numeroCRF = resultados.getString("numeroCRF");
                boolean isAdministrador = resultados.getBoolean("isAdministrador");
                lista.add(new Funcionario(idFuncionario,cpfFuncionario, nomeCompleto, genero, email, salario, diasTrabalhados, numeroCRF, isAdministrador));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

//    Remove um funcionario.
    public void removeFuncionario(Funcionario f){

        Connection conn= ConexaoMySQL.getInstance();

        try{
            String sql = "DELETE FROM projeto_farmacia.Funcionario WHERE idFuncionario = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, f.getIdFuncionario());
            stmt.execute();
            stmt.close();
            conn.close();
        } catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
