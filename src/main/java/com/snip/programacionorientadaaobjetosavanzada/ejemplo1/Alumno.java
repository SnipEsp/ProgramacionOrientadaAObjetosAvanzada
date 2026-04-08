package com.snip.programacionorientadaaobjetosavanzada.ejemplo1;

import java.time.LocalDate;

// Cuando tenemos una herencia, y en la Superclase tenemos un constructor, debemos llamarlo en el constructor de la subclase.
public class Alumno extends Persona {
    private String grupo;
    private double notaMedia;

    // Constructor de la subclase para que pueda inicializar los atributos de la Superclase
    public Alumno(String nombre, String apellidos, LocalDate fechaNacimiento, String grupo, double notaMedia) {
        super(nombre, apellidos, fechaNacimiento);
        setGrupo(grupo);
        setNotaMedia(notaMedia);
    }

    //Este otro constructor es el que se crea por defecto, pero no es el que usamos, daría error.
    /* public Alumno() {
        super();
    }
    */
    private void setGrupo(String grupo) {
        if (grupo != null && !grupo.isBlank()) {
            this.grupo = grupo;
        } else {
            throw new IllegalArgumentException("El grupo no puede ser nulo ni vacio");
        }
    }

    public String getGrupo() {
        return grupo;
    }

    private void setNotaMedia(double notaMedia) {
        if (notaMedia >= 0 && notaMedia <= 10) {
            this.notaMedia = notaMedia;
        } else {
            throw new IllegalArgumentException("La nota media debe estar comprendida entre 0 y 10");
        }
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    // Para refinar metodos, debemos usar Super.(nombreMetodo)();
    @Override // Esto hace que en la cadena de herencia existe el mismo metodo pero queremos cambiar su comportamiento
    // El @Override es una anotacion que indica que el metodo redefinido es el mismo que el de la SuperClase, comprueba que el metodo exista en la SuperClase antes de poder usarlo.
    public String toString() {
        //return String.format("%s Alumno (grupo=%s, notaMedia=%s)", super.toString(), grupo, notaMedia);
        // Para poder sacar por el toString de la subclase con los datos de la SuperClase podemos redefinir el metodo haciendo que use los metodos Get de la SuperClase para mostrar los datos.
        return String.format("Alumno (nombre=%s, apellidos=%s, fechaNacimiento=%s, grupo=%s, notaMedia=%s)", getNombre(), getApellidos(), getFechaNacimiento(), grupo, notaMedia);
    }

}
