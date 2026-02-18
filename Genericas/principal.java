package Genericas;

public class principal {
    public static void main(String[] args) {
        pila<Integer> pilaEntero = new pila<>(5);
        pilaEntero.push(5);
        pilaEntero.push(10);
        pilaEntero.push(2);
        System.out.println("Pila Enteros: ");
        System.out.println(pilaEntero.pop());
        System.out.println(pilaEntero.pop());
        System.out.println(pilaEntero.pop());
        pila<Double> pilaDoble= new pila<>(5);
        pilaDoble.push(6.1);
        pilaDoble.push(2.5);
        pilaDoble.push(7.1);
        System.out.println("Pila Dobles: ");
        System.out.println(pilaDoble.pop());
        System.out.println(pilaDoble.pop());
        System.out.println(pilaDoble.pop());
        pila<String> pilaCadena = new pila<>(5);
        pilaCadena.push("estas");
        pilaCadena.push("como");
        pilaCadena.push("hola");
        System.out.println("Pila cadena: ");
        System.out.println(pilaCadena.pop());
        System.out.println(pilaCadena.pop());
        System.out.println(pilaCadena.pop());
        pila pilaNada = new pila(5);
        pilaNada.push(5);
        pilaNada.push(2.1);
        pilaNada.push("hola");
        System.out.println("Pila sin tipo: ");
        System.out.println(pilaNada.pop());
        System.out.println(pilaNada.pop());
        System.out.println(pilaNada.pop());
    }
}
