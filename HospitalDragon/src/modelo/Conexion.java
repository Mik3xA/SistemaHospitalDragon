/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author B1ack
 */
public class Conexion {
    private final String base = "hospital_dragon";
    private final String user = "root";
    private final String password = "root"; 
    private final String url = "jdbc:mysql://localhost:3306/" + base;
    private Connection con = null;

    public Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encuentra el Driver. " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error de conexion a MySQL: " + e.getMessage());
        }
        return con;
    }

 
    public static void main(String[] args) {
        Conexion prueba = new Conexion();
        if (prueba.getConexion() != null) {
            System.out.println("¡EXITO! Conectado a Docker y MySQL correctamente.");
        } else {
            System.out.println("FALLO la conexion. Revisa que Docker este corriendo.");
        }
    }
}