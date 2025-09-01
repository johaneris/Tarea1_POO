package run;

import models.CuentaBancaria;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int opcion;
        CuentaBancaria cuentaBancaria = null;



        do{
            System.out.println("1. Ingrese el titular de la cuenta");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Datos de su cuenta");
            System.out.println("5. salir");
            opcion = input.nextInt();
            input.nextLine(); // limpiar buffer



            switch(opcion){

                case 1:
                    System.out.print("Ingrese el nombre del titular: ");
                    String titular = input.nextLine();
                    cuentaBancaria = new CuentaBancaria(titular);
                    break;
                case 2:

                    System.out.print("Ingrese el saldo a depositar: ");
                     double saldoAdepositar = input.nextDouble();
                     cuentaBancaria.depositar(saldoAdepositar);
                    break;
                case 3:

                       System.out.print("Ingrese el saldo a retirar: ");
                       double saldoAretirar = input.nextDouble();
                       cuentaBancaria.retirar(saldoAretirar);
                       break;
                case 4:

                       String infoDeCuenta = String.format("La informacion de su cuenta es la siguiente: %s", cuentaBancaria.infoCuenta());
                       System.out.println(infoDeCuenta);
                       break;
                case 5:
                    System.out.print("saliendo");
                    break;
            }
        }while(opcion != 5);










    }
}