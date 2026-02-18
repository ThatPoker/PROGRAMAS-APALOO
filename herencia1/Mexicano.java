package herencia1;

public class Mexicano extends Humano {
    private String CURP;
    Mexicano(String Nombre, String Apellido, int Edad, String CURP){
        super(Nombre, Apellido, Edad);
        this.CURP=CURP;
    }
    public String getInformacion(){
        return getNombreCompleto() + getEdad() + " "+ CURP;
    }
}

