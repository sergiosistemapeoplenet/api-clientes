package br.com.cotiinformatica.api_clientes.factories;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    //Atributos
    private String host;
    private String user;
    private String pass;

    //Método para abrir conexão com o banco de dados
    public Connection createConnection() throws Exception {

        //Preenchendo os valores para conexão com o banco
        host = "jdbc:postgresql://ep-quiet-unit-boksvcjz-pooler.c-11.us-east-2.aws.neon.tech:5432/neondb";
        user = "neondb_owner";
        pass = "npg_OUT2l4VxXFsZ";

        //Abrindo e retornando uma conexão com o banco
        return DriverManager.getConnection(host, user, pass);
    }
}
