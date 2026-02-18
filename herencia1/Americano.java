package herencia1;

public class Americano extends Humano   {
    private String SNN;
    Americano(String Nombre, String Apellido, int Edad, String SNN){
        super(Nombre, Apellido, Edad);
        this.SNN=SNN;
    }
    public String getInformacion(){
        return getNombreCompleto() + getEdad() + " "+SNN;
    }
}
