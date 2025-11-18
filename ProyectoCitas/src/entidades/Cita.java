/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import entidades.Paciente;
import entidades.Doctor;
import java.util.Date;
import enums.EstadoCita;

public class Cita {

    private EstadoCita estado;
    private Date fecha;
    private String hora;
    private int idCita;
    private Paciente paciente;
    private Doctor doctor;

    public Cita() {}

    public Cita(Date fecha, String hora, Paciente paciente, Doctor doctor) {
        this.estado = EstadoCita.PENDIENTE;
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.doctor = doctor;
    }

    public void agendar() {
        this.estado = EstadoCita.CONFIRMADA;
    }

    public void cancelar() {
        this.estado = EstadoCita.CANCELADA;
    }

    public void reagendar(Date nuevaFecha, String nuevaHora) {
        this.fecha = nuevaFecha;
        this.hora = nuevaHora;
        this.estado = EstadoCita.PENDIENTE;
    }

    public boolean validarDisponibilidad() {
        // Simula validación en BD
        System.out.println("Validando disponibilidad en MySQL...");
        return true; // disponible
    }

    public EstadoCita getEstado() {
        return estado;
    }
}
