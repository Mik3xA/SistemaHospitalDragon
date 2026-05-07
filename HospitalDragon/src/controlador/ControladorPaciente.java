/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Paciente;
import modelo.PacienteDAO;
import modelo.Receta;
import modelo.RecetaDAO;
import vista.FrmPrincipal;

/**
 *
 * @author B1ack
 */
public class ControladorPaciente implements ActionListener {

   private Paciente mod;
    private PacienteDAO modC;
    private Receta modReceta;
    private RecetaDAO modCReceta;
    private FrmPrincipal frm;

    public ControladorPaciente(Paciente mod, PacienteDAO modC, Receta modReceta, RecetaDAO modCReceta, FrmPrincipal frm) {
        this.mod = mod;
        this.modC = modC;
        this.modReceta = modReceta;
        this.modCReceta = modCReceta;
        this.frm = frm;
        

        this.frm.btnBuscar.addActionListener(this);
        this.frm.btnGuardar.addActionListener(this);
        this.frm.btnModificar.addActionListener(this);
        this.frm.btnEliminar.addActionListener(this);
        this.frm.btnIrReceta.addActionListener(this);
        

        this.frm.btnGuardarReceta.addActionListener(this);
        this.frm.btnBuscarReceta.addActionListener(this);
        this.frm.btnModificarReceta.addActionListener(this);
        this.frm.btnEliminarReceta.addActionListener(this);
        
        frm.txtFolioReceta.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                
                if (frm.txtFolioReceta.getText().equals("Ingresar Folio de Receta")) {
                    frm.txtFolioReceta.setText("");
                    frm.txtFolioReceta.setForeground(new java.awt.Color(0, 0, 0)); 
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                
                if (frm.txtFolioReceta.getText().isEmpty()) {
                    frm.txtFolioReceta.setForeground(new java.awt.Color(153, 153, 153));
                    frm.txtFolioReceta.setText("Ingresar Folio de Receta");
                }
            }
        });
    }
    
    

    @Override
    public void actionPerformed(ActionEvent e) {
   
        if (e.getSource() == frm.btnGuardar) {
            extraerDatosPaciente();
            if (modC.registrar(mod)) {
                JOptionPane.showMessageDialog(null, "Paciente Guardado");
                limpiarCajas();
            }
        }
        
        if (e.getSource() == frm.btnBuscar) {
            mod.setIdExpediente(Integer.parseInt(frm.txtIdBusqueda.getText()));
            if (modC.buscar(mod)) {
                llenarCamposPaciente();
                activarBotonesPaciente(true);
            } else { JOptionPane.showMessageDialog(null, "No encontrado"); }
        }

        if (e.getSource() == frm.btnIrReceta) {
            frm.txtIdPacienteReceta.setText(frm.txtIdBusqueda.getText());
            frm.jTabbedPane1.setSelectedIndex(1);
        }

       
        if (e.getSource() == frm.btnGuardarReceta) {
            if(frm.txtIdPacienteReceta.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "ERROR: Debe asociar un paciente primero");
                return;
            }
            extraerDatosReceta();
            if (modCReceta.guardar(modReceta)) {
                JOptionPane.showMessageDialog(null, "Receta Guardada");
                limpiarCajasReceta();
            }
        }

        if (e.getSource() == frm.btnBuscarReceta) {
            modReceta.setIdReceta(Integer.parseInt(frm.txtFolioReceta.getText()));
            if (modCReceta.buscar(modReceta)) {
                frm.txtIdPacienteReceta.setText(String.valueOf(modReceta.getIdExpedientePaciente()));
                frm.txtMatricula.setText(modReceta.getMatriculaMedico());
                frm.txtFecha.setText(modReceta.getFechaEmision());
                frm.txtIndicaciones.setText(modReceta.getIndicaciones());
            } else { JOptionPane.showMessageDialog(null, "Receta no encontrada"); }
        }
        
        if (e.getSource() == frm.btnModificarReceta) {
            modReceta.setIdReceta(Integer.parseInt(frm.txtFolioReceta.getText()));
            extraerDatosReceta();
            if (modCReceta.modificar(modReceta)) {
                JOptionPane.showMessageDialog(null, "Receta Modificada");
            }
        }

        if (e.getSource() == frm.btnEliminarReceta) {
            modReceta.setIdReceta(Integer.parseInt(frm.txtFolioReceta.getText()));
            if (modCReceta.eliminar(modReceta)) {
                JOptionPane.showMessageDialog(null, "Receta Eliminada");
                limpiarCajasReceta();
            }
        }
    }

  
    private void extraerDatosReceta() {
        modReceta.setIdExpedientePaciente(Integer.parseInt(frm.txtIdPacienteReceta.getText()));
        modReceta.setMatriculaMedico(frm.txtMatricula.getText());
        modReceta.setFechaEmision(frm.txtFecha.getText());
        modReceta.setIndicaciones(frm.txtIndicaciones.getText());
    }

    private void extraerDatosPaciente() {
        mod.setNombrePaciente(frm.txtNombre.getText());
        mod.setEdad(Integer.parseInt(frm.txtEdad.getText()));
        mod.setPeso(Double.parseDouble(frm.txtPeso.getText()));
        mod.setTalla(Double.parseDouble(frm.txtTalla.getText()));
        mod.setTipoSangre(frm.txtSangre.getText());
        mod.setAlergias(frm.txtAlergias.getText());
    }

    private void llenarCamposPaciente() {
        frm.txtNombre.setText(mod.getNombrePaciente());
        frm.txtEdad.setText(String.valueOf(mod.getEdad()));
        frm.txtPeso.setText(String.valueOf(mod.getPeso()));
        frm.txtTalla.setText(String.valueOf(mod.getTalla()));
        frm.txtSangre.setText(mod.getTipoSangre());
        frm.txtAlergias.setText(mod.getAlergias());
    }

    private void activarBotonesPaciente(boolean estado) {
        frm.btnModificar.setEnabled(estado);
        frm.btnEliminar.setEnabled(estado);
        frm.btnIrReceta.setEnabled(estado);
    }

    private void limpiarCajas() {
        frm.txtIdBusqueda.setText("");
        frm.txtNombre.setText("");
        frm.txtEdad.setText("");
        frm.txtPeso.setText("");
        frm.txtTalla.setText("");
        frm.txtSangre.setText("");
        frm.txtAlergias.setText("");
        activarBotonesPaciente(false);
    }

    private void limpiarCajasReceta() {
        frm.txtFolioReceta.setText("");
        frm.txtIdPacienteReceta.setText("");
        frm.txtMatricula.setText("");
        frm.txtFecha.setText("");
        frm.txtIndicaciones.setText("");
    }
}