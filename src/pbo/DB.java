/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author sectra
 */
public class DB {
    
    private static DB instance;
    private Connection connection;

    private final String URL = "jdbc:mysql://localhost:3306/tugas_po";
    private final String USER = "root";
    private final String PASSWORD = "";

    // Private constructor → prevents instantiation
    private DB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // Public method to get instance
    public static DB getInstance() {
        if (instance == null) {
            instance = new DB();
        }
        return instance;
    }

    // Getter for connection
    public Connection getConnection() {
        return connection;
    }
}
