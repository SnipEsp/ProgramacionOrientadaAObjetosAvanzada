package com.snip.programacionorientadaaobjetosavanzada.ejemplo1;

import java.time.LocalDate;

public class Persona {
    private String nombre;
    private String apellidos;
    private LocalDate fechaNacimiento;


    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni vacio");
        }
    }

    public Persona(String nombre, String apellidos, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setApellidos(String apellidos) {
        if (apellidos != null && !apellidos.isBlank()) {
            this.apellidos = apellidos;
        } else {
            throw new IllegalArgumentException("Los apellidos no pueden ser nulos ni vacios");
        }
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        if (fechaNacimiento != null) {
            this.fechaNacimiento = fechaNacimiento;
        } else {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser nula");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    @Override
    public String toString() {
        return String.format("Persona (nombre=%s, apellidos=%s, fechaNacimiento=%s)", nombre, apellidos, fechaNacimiento);
    }
}
