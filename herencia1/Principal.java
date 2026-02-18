package herencia1;

public class Principal {
    public static void main(String[] args) {
        Mexicano person1 = new Mexicano("Juan", "Perez", 17, "CURPGENERICO");
        Americano person2 = new Americano("Americano","Smith",30,"515666561");
        Humano person3 = new Humano("Mario", "Gener", 20);
        System.out.println("Mexicano "+person1.getInformacion());
        System.out.println("Americano "+person2.getInformacion());
        System.out.println("Humano "+person3.getNombreCompleto()+ person3.getEdad());
    }
}
