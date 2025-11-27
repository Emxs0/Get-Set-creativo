package pqtObjetos;

public class Persona {
    //Atributos
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private char sexo;
    private int edad;
    private String direccion;

    

    //Constructor por defecto
    public Persona() {
    }

    //Constructor de copia
    public Persona(Persona persona) {
        this.nombre = persona.nombre;
        this.apellidoPaterno = persona.apellidoPaterno;
        this.apellidoMaterno = persona.apellidoMaterno;
        this.sexo = persona.sexo;
        this.edad = persona.edad;
        this.direccion = persona.direccion;
    }

    //Constructor comun
    public Persona(String nom, String app, String apm, char sexo, int edad, String dir) {
        this.nombre = nom;
        this.apellidoPaterno = app;
        this.apellidoMaterno = apm;
        this.sexo = sexo; 
        this.edad = edad;
        this.direccion = dir;
    }

  
    public void imprimirSiEsMayorDeEdad() {
        if (this.edad >= 18) { // Se corrigió la lógica y la sintaxis del if-else
            System.out.println("Es mayor de edad");
        } else {
            System.out.println("Es menor de edad"); // Se corrigió el error de tipeo
        }
    }

  
    public String mostrarDatos() {
        String datos = "Los datos son: \n";
        datos += "Nombre: " + this.nombre + "\n"; // Se agregó el nombre que faltaba
        datos += "Apellido Paterno: " + this.apellidoPaterno + "\n";
        datos += "Apellido Materno: " + this.apellidoMaterno + "\n";
        datos += "Sexo: " + this.sexo + "\n";
        datos += "Edad: " + this.edad + "\n";
        datos += "Dirección: " + this.direccion + "\n";
        return datos;
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}