public class Estudiante{
    private String name;
    private int edad;
    private String apellido;
    private int codigoPucp;

    public Estudiante(int codigoPucp, String apellido, int edad, String name) {
        this.codigoPucp = codigoPucp;
        this.apellido = apellido;
        this.edad = edad;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getCodigoPucp() {
        return codigoPucp;
    }

    public void setCodigoPucp(int codigoPucp) {
        this.codigoPucp = codigoPucp;
    }
}