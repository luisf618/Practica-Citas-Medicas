/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import interfaces.Procesos;

public class Paciente implements Procesos {

    private String correo;
    private int edad;
    private int idPaciente;
    private String nombre;

    public Paciente() {}

    public Paciente(String correo, int edad, int idPaciente, String nombre) {
        this.correo = correo;
        this.edad = edad;
        this.idPaciente = idPaciente;
        this.nombre = nombre;
    }

    @Override
    public void modificar() {
        System.out.println("Modificando paciente...");
    }

    @Override
    public void registrar() {
        System.out.println("Registrando paciente...");
    }

    public boolean validarInformacion() {
        return correo != null && !correo.isBlank()
                && nombre != null && !nombre.isBlank()
                && edad > 0;
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getIdPaciente() { return idPaciente; }
}
