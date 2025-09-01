package models;
/*Desarrollar una clase Estudiante con atributos nombre, matricula y
promedio. Implementar un método que indique si el estudiante aprobó (promedio >= 70).*/


public class Estudiante {

    private String nombre;
    private String matricula;
    private double promedio;


    //constructor;
    public Estudiante() {
    }

    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }
    public String EstadoEstudiante(double promedio) {

        String estado;
        this.promedio = promedio;
        if (this.promedio < 70) {
            estado = "No aprobo";
        } else {
            estado = "Aprobo";
        }
            return estado;
    }
}
