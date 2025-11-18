/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import entidades.Cita;
import entidades.Paciente;
import entidades.Doctor;
import java.util.List;
import java.util.ArrayList;

public class GestorCita {

    private List<Paciente> pacientes = new ArrayList<>();
    private List<Doctor> doctores = new ArrayList<>();

    public void aprobarCita(Cita cita) {
        cita.agendar();
        System.out.println("Cita aprobada.");
    }

    public void enviarCorreo(String correo, String mensaje) {
        System.out.println("Enviando correo a " + correo + ": " + mensaje);
    }

    public List<Doctor> mostrarDoctor() {
        return doctores;
    }

    public List<Paciente> mostrarPaciente() {
        return pacientes;
    }

    public void registrarDoctor(Doctor d) {
        doctores.add(d);
    }

    public void registrarPaciente(Paciente p) {
        pacientes.add(p);
    }
}

