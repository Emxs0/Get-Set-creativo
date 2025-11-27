package pqtObjetos;


public class GeneradorDeApodos {


    public static String generarApodo(Persona persona) {
        String nombre = persona.getNombre();
        int edad = persona.getEdad();
        char primeraLetra = nombre.toUpperCase().charAt(0);

        String apodo = "";

        // Apodos basados en la primera letra del nombre
        switch (primeraLetra) {
            case 'A':
                apodo = "Águila ";
                break;
            case 'B':
                apodo = "Búho ";
                break;
            case 'C':
                apodo = "Cóndor ";
                break;
            case 'D':
                apodo = "Delfín ";
                break;
            case 'E':
                apodo = "Elefante ";
                break;
            case 'F':
                apodo = "Fénix ";
                break;
            case 'G':
                apodo = "Gato ";
                break;
            case 'H':
                apodo = "Halcon ";
                break;
            case 'I':
                apodo = "Iguana ";
                break;
            case 'J':
                apodo = "Jaguar ";
                break;
            case 'K':
                apodo = "Koala ";
                break;
            case 'L':
                apodo = "León ";
                break;
            case 'M':
                apodo = "Mono ";
                break;
            case 'N':
                apodo = "Nutria ";
                break;
            case 'O':
                apodo = "Oso ";
                break;
            case 'P':
                apodo = "Panda ";
                break;
            case 'Q':
                apodo = "Quetzal ";
                break;
            case 'R':
                apodo = "Rinoceronte ";
                break;
            case 'S':
                apodo = "Serpiente ";
                break;
            case 'T':
                apodo = "Tigre ";
                break;
            case 'U':
                apodo = "Unicornio ";
                break;
            case 'V':
                apodo = "Vaca ";
                break;
            case 'W':
                apodo = "Wombat ";
                break;
            case 'X':
                apodo = "Xenon ";
                break;
            case 'Y':
                apodo = "Yak ";
                break;
            case 'Z':
                apodo = "Zorro ";
                break;
            default:
                apodo = "Misterioso ";
                break;
        }

        // Apodos basados en la edad
        if (edad < 18) {
            apodo += "Joven";
        } else if (edad < 30) {
            apodo += "Veloz";
        } else if (edad < 50) {
            apodo += "Sabio";
        } else {
            apodo += "Legendario";
        }

        return apodo;
    }
}