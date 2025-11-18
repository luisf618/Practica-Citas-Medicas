/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import services.GestorCita;
import entidades.Cita;
import entidades.Paciente;
import entidades.Doctor;
import java.util.Date;

public class SistemaUI {

    public void solicitarAgendar(Date fecha, String hora, Paciente paciente, Doctor doctor) {
        System.out.println("Paciente solicita agendar...");

        // crearGestor()
        GestorCita gestor = new GestorCita();

        // nuevaCita()
        Cita cita = new Cita(fecha, hora, paciente, doctor);

        // validarDisponibilidad()
        if(cita.validarDisponibilidad()){

            // guardarCita() - simulado agregando cita al doctor
            doctor.agregarCita(cita);

            // confirmarCita()
            gestor.aprobarCita(cita);

            // informarExito()
            System.out.println("Cita registrada con éxito!");
        }
    }
}

