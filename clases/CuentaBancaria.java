package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    
    //Atributos
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    //Constructor
    public CuentaBancaria(double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = generarNumeroCuenta();
        listaDeCuentasBancarias.add(this);
    }

    //Getters y Setters
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    //Generador Random de numero de cuenta
    private int generarNumeroCuenta(){
        Random random = new Random();
        int numeroCuenta = 100000 + random.nextInt(900000);
        return numeroCuenta;
    }

    //Método de deposito
    public void depositar(double monto){
        if(monto > 0){
            saldo += monto;
            System.out.println("Deposito realizado de forma exitosa, por el monto de $" + monto);
        }else{
            System.out.println("Monto no valido para depositar");
        }
    }

    //Método de retiro de dinero
    public void retirar(double monto){
        if(monto <= saldo && monto > 0){
            saldo -= monto;
            System.out.println("Retiro exitoso, por el monto de $" + monto);
        }else if (monto > saldo){
            System.out.println("Saldo insuficiente");
        }else{
            System.out.println("Monto a retirar invalido");
        }
    }

    //Método que despliega información de la cuenta y el titular
    public void despliegaInformacion(){
        System.out.println("Numero de cuenta: " + numeroCuenta);
        System.out.println("Titular de la cuenta: " + titular.getNombre() + ", Edad: " + titular.getEdad());
        System.out.println("Saldo de la cuenta: $" + saldo);
    }

    //Método estático que recorre el array e imprime la lista de cuenta y su información
    public static void imprimeInformacionDeTodasLasCuentas(){
        for(CuentaBancaria cuenta : listaDeCuentasBancarias){
            cuenta.despliegaInformacion();
            System.out.println("-------------------------------------\n");
        }
    }
}
