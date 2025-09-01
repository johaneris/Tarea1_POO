package run;

import models.Coche;

import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        String modelo = JOptionPane.showInputDialog("Ingrese el modelo: ");
        String marca = JOptionPane.showInputDialog("Ingrese la marca: ");
        String año = JOptionPane.showInputDialog("Ingrese el año: ");

        Coche coche = new Coche(modelo, marca, año);

        String mostrarInfoCohete = String.format("La info del coche es la siguiente: %s", coche.mostrarInfo());

        JOptionPane.showMessageDialog(null, mostrarInfoCohete);

    }
}