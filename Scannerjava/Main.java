import java.util.Scanner;

public class Main {

    public static void main(String [] args){
        double totalApagar;
        Scanner entrada = new Scanner (System.in);

        System.out.print("Introduzca la cantidad de articulos:");
        double cant = entrada.nextDouble();

        System.out.print("Introduzca el precio: ");
        double price = entrada.nextDouble();

        System.out.println("Cantidad: "+cant);
        Facturar miFactura = new Facturar (cant, price);
        totalApagar = miFactura.calcularVenta();

       
        if (totalApagar > 100.0) {
           
            System.out.println("\n¡Felicidades! Tu compra supera los 100.00 y has desbloqueado un descuento del 15%!");
            
            double descuento = totalApagar * 0.15;
            totalApagar -= descuento;
            
            System.out.println("Descuento aplicado: -" + String.format("%.2f", descuento));
           
            System.out.println("El nuevo total a pagar es: " + String.format("%.2f", totalApagar));
        }    
    
         else {
            
            System.out.println("El total de la factura es: " + String.format("%.2f", totalApagar));
        }
        System.out.println("\n¡Gracias por tu compra!");
    }
}