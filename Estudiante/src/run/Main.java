package run;

import models.Estudiante;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Estudiante estudiante = null;

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = entrada.nextLine();
        System.out.print("Ingrese la matricula del estudiante: ");
        String matricula = entrada.nextLine();
        System.out.print("Ingrese el promedio del estudiante: ");
        double promedio = entrada.nextDouble();

        estudiante = new Estudiante(nombre, matricula, promedio);

        String estado = estudiante.EstadoEstudiante(promedio);
        System.out.printf("El estudiante %s %s",estudiante.getNombre(),estado);

    }
}