import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    public static void main(String[] args){

        //Instancias de la clase Persona
        Persona persona1 = new Persona("Lucy Chen", 27);
        Persona persona2 = new Persona("Jackson West", 26);
        Persona persona3 = new Persona("John Nolan", 40);

        //Instancias de la clase CuentaBancaria
        CuentaBancaria cuenta1 = new CuentaBancaria(3000.00, persona1);
        CuentaBancaria cuenta2 = new CuentaBancaria(2200.00, persona2);
        CuentaBancaria cuenta3 = new CuentaBancaria(15000.00, persona3);

        //Operaciones de deposito y retiro
        System.out.println("Operaciones de deposito y retiro:\n");
        cuenta1.depositar(200.00);
        System.out.println("Saldo actual: $" + cuenta1.getSaldo());
        cuenta1.retirar(500.00);
        System.out.println("Saldo actual: $" + cuenta1.getSaldo());
        System.out.println("----------------------");

        cuenta2.depositar(25.00);
        System.out.println("Saldo actual: $" + cuenta2.getSaldo());
        cuenta2.retirar(3000.00);
        System.out.println("Saldo actual: $" + cuenta2.getSaldo());
        System.out.println("----------------------");

        cuenta3.depositar(100.00);
        System.out.println("Saldo actual: $" + cuenta3.getSaldo());
        cuenta3.retirar(5000.00);
        System.out.println("Saldo actual: $" + cuenta3.getSaldo());
        System.out.println("----------------------");

        // Se imprime toda la información de las Cuentas Bancarias
        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
