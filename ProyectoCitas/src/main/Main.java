/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import ui.SistemaUI;
import entidades.Especialidad;
import entidades.Paciente;
import entidades.Doctor;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Paciente p = new Paciente("correo@gmail.com", 30, 1, "Carlos Andrade");
        Especialidad esp = new Especialidad(1, "Cardiología");
        Doctor d = new Doctor(10, "Dr. Pérez", esp);

        SistemaUI ui = new SistemaUI();
        ui.solicitarAgendar(new Date(), "10:00", p, d);
    }
}

