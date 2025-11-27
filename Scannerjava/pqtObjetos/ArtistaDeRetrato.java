package pqtObjetos;

/**
 * Clase creativa que genera retratos ASCII simples basados en los atributos de una Persona.
 */
public class ArtistaDeRetrato {

    /**
     * Genera un retrato ASCII simple para la persona dada.
     * @param persona La persona para la cual generar el retrato.
     * @return Un String con el retrato ASCII.
     */
    public static String generarRetrato(Persona persona) {
        char sexo = persona.getSexo();
        int edad = persona.getEdad();

        String retrato = "";

        // Cabeza básica
        if (sexo == 'M' || sexo == 'm') {
            retrato += "  .-\"\"\"\"-.\n";
            retrato += " /        \\\n";
            retrato += "|    O O   |\n";
            retrato += " \\   ^    /\n";
            retrato += "  '------'\n";
        } else if (sexo == 'F' || sexo == 'f') {
            retrato += "  .-\"\"\"\"-.\n";
            retrato += " /        \\\n";
            retrato += "|    * *   |\n";
            retrato += " \\   ~    /\n";
            retrato += "  '------'\n";
        } else {
            retrato += "  .-\"\"\"\"-.\n";
            retrato += " /        \\\n";
            retrato += "|    ? ?   |\n";
            retrato += " \\   -    /\n";
            retrato += "  '------'\n";
        }

        // Agregar detalles basados en la edad
        if (edad < 18) {
            retrato += "  (Joven)\n";
        } else if (edad < 30) {
            retrato += "  (Adulto)\n";
        } else if (edad < 50) {
            retrato += "  (Maduro)\n";
        } else {
            retrato += "  (Sabio)\n";
        }

        return retrato;
    }
}