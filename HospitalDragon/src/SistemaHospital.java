/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import controlador.ControladorPaciente;
import modelo.Paciente;
import modelo.PacienteDAO;
import modelo.Receta;
import modelo.RecetaDAO;
import vista.FrmPrincipal;

/**
 *
 * @author B1ack
 */
public class SistemaHospital {
    public static void main(String[] args) {
        
        Paciente modPaciente = new Paciente();
        PacienteDAO modCPaciente = new PacienteDAO();
        Receta modReceta = new Receta();
        RecetaDAO modCReceta = new RecetaDAO();
        
        FrmPrincipal frm = new FrmPrincipal();
        
        ControladorPaciente ctrl = new ControladorPaciente(modPaciente, modCPaciente, modReceta, modCReceta, frm);
        
        frm.setVisible(true);
        frm.setLocationRelativeTo(null);
    }
}