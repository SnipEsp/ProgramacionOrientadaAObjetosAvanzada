package com.snip.programacionorientadaaobjetosavanzada.ejemplo1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Persona");
        Persona persona = new Persona("Juan", "Perez Hernandez", LocalDate.of(2000, 1, 1));
        System.out.println(persona);
        Alumno alumno = new Alumno("Juan", "Perez Hernandez", LocalDate.of(2000, 1, 1), "1A", 5.5);
        System.out.println("Alumno");
        System.out.println(alumno);

    }

}
