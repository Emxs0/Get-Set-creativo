package pqtObjetos;

public class Principal {
    public static void main(String[] args) {
        
        //Guardamos los datos usando el constructor
        Persona persona = new Persona("Linda", "Gómez", "Pérez", 'M', 28, "Calle Ariban, Madrid");
        System.out.println(persona.mostrarDatos());
        persona.imprimirSiEsMayorDeEdad();
        persona.setEdad(17);
        persona.imprimirSiEsMayorDeEdad();
    }
}
