package pqtObjetos;

/**
 * Clase creativa que predice el futuro de una Persona de manera divertida.
 */
public class ProfetaDelFuturo {

    /**
     * Predice un futuro creativo para la persona dada.
     * @param persona La persona para la cual predecir el futuro.
     * @return Un String con la predicción.
     */
    public static String predecirFuturo(Persona persona) {
        int edad = persona.getEdad();
        char sexo = persona.getSexo();

        String prediccion = "En el futuro, " + persona.getNombre() + " ";

        if (edad < 18) {
            prediccion += "se convertirá en un gran inventor y creará robots que ayudan a la humanidad.";
        } else if (edad < 30) {
            if (sexo == 'M' || sexo == 'm') {
                prediccion += "será un aventurero que explorará mundos lejanos y descubrirá nuevas especies.";
            } else {
                prediccion += "será una artista famosa cuyas pinturas inspirarán a generaciones futuras.";
            }
        } else if (edad < 50) {
            prediccion += "liderará un proyecto innovador que cambiará la forma en que vivimos.";
        } else {
            prediccion += "compartirá sus sabias historias con el mundo, convirtiéndose en un mentor legendario.";
        }

        return prediccion;
    }
}