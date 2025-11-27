package actividad2;

import java.util.Scanner;

public class CuentaCorriente {

    public static void main(String[] args) {
        double monto;
        Scanner scn = new Scanner(System.in);

       
        Usuario cuenta1 = new Usuario("Juan Perez", 22000);
        System.out.println("--- Cuenta 1 Creada ---");
        System.out.println(cuenta1.getDatosCuenta());
        System.out.println("************************\n");

        Usuario cuenta2 = new Usuario("Diana Prince", 178000);
        System.out.println("--- Cuenta 2 Creada ---");
        System.out.println(cuenta2.getDatosCuenta());
        System.out.println("************************\n");

        
        System.out.println("¿Que operacion desea realizar?:\n A = Consultar datos de cuenta\n B = Retiros\n T = Transferencias\n I = Invertir");
        String seleccion = scn.nextLine();

        // toUpperCase() para que ignore si se ingresa minúscula o mayúscula
        switch (seleccion.toUpperCase()) {

            // Ver datos de cuentas
            case "A":
                System.out.println("Seleccione una cuenta (1 o 2)");
                int cuen = scn.nextInt();
                switch (cuen) {
                    case 1:
                        System.out.println(cuenta1.getDatosCuenta());
                        break;
                    case 2:
                        System.out.println(cuenta2.getDatosCuenta());
                        break;
                    default:
                        System.out.println("No existe esa cuenta.");
                        break;
                }
                break;

            // Retirar montos de dinero de una cuenta
            case "B":
                System.out.println("Seleccione una cuenta para el retiro (1 o 2)");
                cuen = scn.nextInt();
                switch (cuen) {
                    case 1:
                        System.out.println("Retiros. Ingrese el monto a retirar:");
                        monto = scn.nextDouble();
                        cuenta1.retirar(monto);
                        System.out.println("--- Saldo Actualizado Cuenta 1 ---");
                        System.out.println(cuenta1.getDatosCuenta());
                        break;
                    case 2:
                        System.out.println("Retiros. Ingrese el monto a retirar:");
                        monto = scn.nextDouble();
                        cuenta2.retirar(monto);
                        System.out.println("--- Saldo Actualizado Cuenta 2 ---");
                        System.out.println(cuenta2.getDatosCuenta());
                        break;
                    default:
                        System.out.println("No existe esa cuenta.");
                        break;
                }
                break;

            // Realizar transferencia entre cuenta 1 y cuenta 2
            case "T":
                System.out.println("Transferencia de Cuenta 1 a Cuenta 2.");
                System.out.println("Ingrese monto a transferir:");
                monto = scn.nextDouble();
                Usuario.transferir(cuenta1, cuenta2, monto);
                System.out.println("\n--- Saldos Actualizados ---");
                System.out.println(cuenta1.getDatosCuenta());
                System.out.println("-----------------------------");
                System.out.println(cuenta2.getDatosCuenta());
                break;

           
            
            case "I":
                System.out.println("Seleccione una cuenta para invertir (1 o 2)");
                cuen = scn.nextInt();
                switch (cuen) {
                    case 1:
                        System.out.println("Inversión. Ingrese el monto a invertir:");
                        monto = scn.nextDouble();
                        cuenta1.invertir(monto);
                        System.out.println("--- Saldo Actualizado Cuenta 1 ---");
                        System.out.println(cuenta1.getDatosCuenta());
                        break;
                    case 2:
                        System.out.println("Inversión. Ingrese el monto a invertir:");
                        monto = scn.nextDouble();
                        cuenta2.invertir(monto);
                        System.out.println("--- Saldo Actualizado Cuenta 2 ---");
                        System.out.println(cuenta2.getDatosCuenta());
                        break;
                    default:
                        System.out.println("No existe esa cuenta.");
                        break;
                }
                break;

            default:
                System.out.println("Opción no válida.");
                break;
        }
        scn.close();
    }
}
