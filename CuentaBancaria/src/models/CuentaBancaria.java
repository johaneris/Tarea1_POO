package models;

/*Crear la clase CuentaBancaria con atributos titular (String) y
saldo (double). Añadir métodos para depositar y retirar dinero.*/

public class CuentaBancaria {

    private String titular;
    private double saldo;


    //contructor
    public CuentaBancaria() {
    }

    public CuentaBancaria(String titular) {
        this.titular = titular;
//        this.saldo = saldo;
    }

    //metodos

    public String infoCuenta(){

        return "La cuenta de: " + titular + " " + " tiene el saldo de: "+ saldo ;
    }

    public void depositar(double montoAdepositar){
        if(montoAdepositar > 0.0){

            saldo = saldo + montoAdepositar;
        }else{
            System.out.println("Saldo insuficiente");
        }
    }

    public void retirar(double montoSacar){

        if (montoSacar > 0){

            saldo = saldo - montoSacar;
        }else{
            System.out.println("monto debe ser mayorr a 0");
        }
    }

}
