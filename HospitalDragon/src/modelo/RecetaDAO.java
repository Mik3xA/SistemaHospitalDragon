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
public class RecetaDAO extends Conexion{
   public boolean guardar(Receta r) {
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "INSERT INTO tbl_recetas (id_expediente, matricula_medico, indicaciones, fecha_emision) VALUES (?, ?, ?, ?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, r.getIdExpedientePaciente());
            ps.setString(2, r.getMatriculaMedico());
            ps.setString(3, r.getIndicaciones());
            ps.setString(4, r.getFechaEmision());
            ps.execute();
            return true;
        } catch (SQLException e) { System.err.println(e); return false;
        } finally { try { con.close(); } catch (SQLException e) { System.err.println(e); } }
    }

    public boolean buscar(Receta r) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConexion();
        // Buscamos por folio_receta
        String sql = "SELECT * FROM tbl_recetas WHERE folio_receta = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, r.getIdReceta());
            rs = ps.executeQuery();
            if (rs.next()) {
                r.setIdExpedientePaciente(rs.getInt("id_expediente"));
                r.setMatriculaMedico(rs.getString("matricula_medico"));
                r.setIndicaciones(rs.getString("indicaciones"));
                r.setFechaEmision(rs.getString("fecha_emision"));
                return true;
            }
            return false;
        } catch (SQLException e) { System.err.println(e); return false;
        } finally { try { con.close(); } catch (SQLException e) { System.err.println(e); } }
    }

    public boolean modificar(Receta r) {
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "UPDATE tbl_recetas SET matricula_medico=?, indicaciones=?, fecha_emision=? WHERE folio_receta=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, r.getMatriculaMedico());
            ps.setString(2, r.getIndicaciones());
            ps.setString(3, r.getFechaEmision());
            ps.setInt(4, r.getIdReceta());
            ps.execute();
            return true;
        } catch (SQLException e) { System.err.println(e); return false;
        } finally { try { con.close(); } catch (SQLException e) { System.err.println(e); } }
    }

    public boolean eliminar(Receta r) {
        PreparedStatement ps = null;
        Connection con = getConexion();
        String sql = "DELETE FROM tbl_recetas WHERE folio_receta=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, r.getIdReceta());
            ps.execute();
            return true;
        } catch (SQLException e) { System.err.println(e); return false;
        } finally { try { con.close(); } catch (SQLException e) { System.err.println(e); } }
    }
}