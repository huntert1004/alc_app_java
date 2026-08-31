package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;

public class Model {
    protected Connection connection;
    protected int id;

    public Model() {
        try {
            Dotenv dotenv = Dotenv.load();

            String host = dotenv.get("DB_HOST");
            String database = dotenv.get("DB_DATABASE");
            String port = dotenv.get("DB_PORT");
            String username = dotenv.get("DB_USERNAME");
            String password = dotenv.get("DB_PASSWORD");

            String url = "jdbc:mysql://" + host + ":" + port + "/" + database;

            connection = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public Integer getId() {
        return id;
    }
}