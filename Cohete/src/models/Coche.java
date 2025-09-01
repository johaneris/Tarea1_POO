package models;

//Diseñar una clase Coche con atributos marca (String), modelo (String) y año (int).
// Añadir un método mostrarInfo() que muestre la información completa del coche

public class Coche {

   private String modelo;
   private String marca;
   private String año;

   public String mostrarInfo() {

      return "Modelo: "+ modelo + "," + " " + "Marca: "+ marca + "," + " " + "Año: " +año;
   }

   //constructores
    public Coche(String modelo, String marca, String año) {
        this.modelo = modelo;
        this.marca = marca;
        this.año = año;
    }

    public Coche() {
    }
}
