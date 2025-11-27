package actividad2;

import java.util.Random;

public class Usuario {
    private String titular;
    private long numero_cuenta;
    private double saldo;

    
    public Usuario(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
        Random aleatorio = new Random();
        this.numero_cuenta = Math.abs(aleatorio.nextLong());
    }

    
    public void retirar(double cantidad) {
        if (cantidad > 0 && this.saldo >= cantidad) {
            this.saldo -= cantidad;
        } else {
            System.out.println("Monto inválido o saldo insuficiente.");
        }
    }

    
    public static void transferir(Usuario origen, Usuario destino, double cantidad) {
        if (cantidad > 0 && origen.saldo >= cantidad) {
            origen.saldo -= cantidad;
            destino.saldo += cantidad;
        } else {
            System.out.println("Monto de transferencia inválido o saldo insuficiente en la cuenta de origen.");
        }
    }

   
    public String getDatosCuenta() {
        return "Titular: " + titular + "\nNumero de cuenta: " + numero_cuenta + "\nSaldo: " + saldo;
    }

   
    public void invertir(double cantidad) {
        if (cantidad <= 0 || cantidad > this.saldo) {
            System.out.println("Monto de inversión inválido o saldo insuficiente.");
            return;
        }

        this.saldo -= cantidad; 
        Random r = new Random();
        
        double retorno = (r.nextDouble() * 0.15) - 0.05;
        double ganancia = cantidad * retorno;
        this.saldo += (cantidad + ganancia); 

        System.out.printf("¡Inversión procesada! Su ganancia ha sido de: $%.2f\n", ganancia);
    }
}