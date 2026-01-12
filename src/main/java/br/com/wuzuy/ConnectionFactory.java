package br.com.wuzuy;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    // URL Conexão JDBC.
    // "jdbc:h2:./banco_de_dados" -> Cria um arquivo para salvar os dados
    private static final String URL = "jdbc:h2:./banco_de_dados;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        //Retorna uma nova conexão
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
