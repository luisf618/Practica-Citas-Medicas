/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.ArrayList;
import java.util.List;
import interfaces.Procesos;

public class Doctor implements Procesos {

    private Especialidad especialidad;
    private int idDoctor;
    private String nombre;
    private List<Cita> agenda = new ArrayList<>();

    public Doctor() {}

    public Doctor(int idDoctor, String nombre, Especialidad especialidad) {
        this.idDoctor = idDoctor;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    @Override
    public void modificar() {
        System.out.println("Modificando doctor...");
    }

    @Override
    public void registrar() {
        System.out.println("Registrando doctor...");
    }

    public List<Cita> obtenerAgenda() {
        return agenda;
    }

    public boolean validarDoctor() {
        return idDoctor > 0 && nombre != null && !nombre.isBlank();
    }

    public void agregarCita(Cita cita) {
        agenda.add(cita);
    }

    public String getNombre() { return nombre; }
}
