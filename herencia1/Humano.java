package herencia1;
public class Humano {
private String Nombre, Apellido;
private int Edad;
Humano(String Nombre,String Apellido,int Edad){
    this.Nombre=Nombre;
    this.Apellido=Apellido;
    this.Edad=Edad;
}

    public String getNombreCompleto() {
        return Nombre+" "+Apellido+" ";
    }
    public int getEdad() {
        return Edad;
    }

}

