package view;

import connection.ConexaoMySQL;

public class TesteConexaoMySQL {

    public static void main(String[] args){
        ConexaoMySQL.getInstance();
        System.out.println(ConexaoMySQL.statusConection());
        ConexaoMySQL.FecharConexao();
        System.out.println();
        System.out.println();
    }
}

