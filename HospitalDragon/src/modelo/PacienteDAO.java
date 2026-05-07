/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author B1ack
 */
public class PacienteDAO extends Conexion {

    public boolean buscar(Paciente p) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConexion(); 

        String sql = "SELECT * FROM tbl_pacientes WHERE id_expediente = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, p.getIdExpediente()); 
            rs = ps.executeQuery(); 

            if (rs.next()) {
                p.setIdExpediente(Integer.parseInt(rs.getString("id_expediente")));
                p.setNombrePaciente(rs.getString("nombre_paciente"));
                p.setEdad(rs.getInt("edad"));
                p.setPeso(rs.getDouble("peso"));
                p.setTalla(rs.getDouble("talla"));
                p.setTipoSangre(rs.getString("tipo_sangre"));
                p.setAlergias(rs.getString("alergias"));
                return true; 
            }
            return false; 
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close(); 
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    public boolean registrar(Paciente p) {
        PreparedStatement ps = null;
        Connection con = getConexion();
        
        String sql = "INSERT INTO tbl_pacientes (nombre_paciente, edad, peso, talla, tipo_sangre, alergias) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getNombrePaciente());
            ps.setInt(2, p.getEdad());
            ps.setDouble(3, p.getPeso());
            ps.setDouble(4, p.getTalla());
            ps.setString(5, p.getTipoSangre());
            ps.setString(6, p.getAlergias());
            
            ps.execute(); 
            return true; 
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close(); 
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    public boolean modificar(Paciente p) {
        PreparedStatement ps = null;
        Connection con = getConexion();
        
        String sql = "UPDATE tbl_pacientes SET nombre_paciente=?, edad=?, peso=?, talla=?, tipo_sangre=?, alergias=? WHERE id_expediente=?";
        
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getNombrePaciente());
            ps.setInt(2, p.getEdad());
            ps.setDouble(3, p.getPeso());
            ps.setDouble(4, p.getTalla());
            ps.setString(5, p.getTipoSangre());
            ps.setString(6, p.getAlergias());
            ps.setInt(7, p.getIdExpediente()); 
            
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }
    public boolean eliminar(Paciente p) {
        PreparedStatement ps = null;
        Connection con = getConexion();
        
        String sql = "DELETE FROM tbl_pacientes WHERE id_expediente=?";
        
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, p.getIdExpediente()); 
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }
}