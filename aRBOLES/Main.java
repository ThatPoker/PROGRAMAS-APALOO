package aRBOLES;

public class Main {

    public static void main(String[] args) {
        Arbol a = new Arbol();
        a.insertarABB('5');
        a.insertarABB('3');
        a.insertarABB('7');
        a.insertarABB('2');
        a.insertarABB('4');
        // a.insertarABB('6');
        // a.insertarABB('9');
        a.imprimirEnhebrado();
    }

}
