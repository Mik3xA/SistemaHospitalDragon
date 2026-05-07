/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author B1ack
 */
public class Receta {
    private int idReceta;
    private int idExpedientePaciente;
    private String matriculaMedico;
    private String fechaEmision;
    private String indicaciones;

    public int getIdReceta() {
        return idReceta;
    }

    public void setIdReceta(int idReceta) {
        this.idReceta = idReceta;
    }

    public int getIdExpedientePaciente() {
        return idExpedientePaciente;
    }

    public void setIdExpedientePaciente(int idExpedientePaciente) {
        this.idExpedientePaciente = idExpedientePaciente;
    }

    public String getMatriculaMedico() {
        return matriculaMedico;
    }

    public void setMatriculaMedico(String matriculaMedico) {
        this.matriculaMedico = matriculaMedico;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }
    
}
