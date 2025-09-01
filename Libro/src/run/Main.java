package run;

import models.Libro;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        String titulo = JOptionPane.showInputDialog("Ingrese el titulo: ");
        String descripcion = JOptionPane.showInputDialog("Ingrese el descripcion: ");
        String nunmPagina = JOptionPane.showInputDialog("Ingrese el numero de pagina: ");
        String autor = JOptionPane.showInputDialog("Ingrese el autor: ");

        Libro libro = new Libro(titulo, autor, nunmPagina, descripcion);

        String Mostrardescripcion = String.format("La descripcion es: %s", libro.getDescripcion());

        JOptionPane.showMessageDialog(null, Mostrardescripcion);
    }
}