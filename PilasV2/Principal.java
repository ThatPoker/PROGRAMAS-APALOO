package PilasV2;

public class Principal {
    public static void main(String[] args) {    
        Pila miPila = new Pila(15);
        miPila.push(10);
        miPila.push(5);
        System.out.println(miPila.pop());
        System.out.println(miPila.pop());
        System.out.println(miPila.pop());
    }
}

