package Colas;

public class Principal {
    public static void main(String[] args) {
        // Creamos tres instancias de las colas, cada una con una capacidad de 5 elementos
        ColaLineal colaLineal = new ColaLineal(5);
        ColaRecorrido colaRecorrido = new ColaRecorrido(5);
        ColaCircular colaCircular = new ColaCircular(5);

        // Pruebas con ColaLineal
        System.out.println("Pruebas con ColaLineal:");
        System.out.println("¿ColaLineal está vacía? " + colaLineal.verificaVacia()); // Debe ser true

        for (int i = 1; i <= 7; i++) {
            System.out.println("Encolando en ColaLineal: " + i);
            colaLineal.encolar(i);
        }

        System.out.println("¿ColaLineal está vacía después de encolar? " + colaLineal.verificaVacia()); // Debe ser false

        System.out.println("Desencolando todos los elementos de ColaLineal:");
        while (!colaLineal.verificaVacia()) {
            System.out.println("Desencolando de ColaLineal: " + colaLineal.desencolar());
        }

        System.out.println("¿ColaLineal está vacía después de desencolar todo? " + colaLineal.verificaVacia()); // Debe ser true

        // Intento de desencolar en una cola vacía
        System.out.println("Intento de desencolar de una ColaLineal vacía: " + colaLineal.desencolar()); // Debería imprimir un mensaje de cola vacía

        // Pruebas con ColaRecorrido
        System.out.println("\nPruebas con ColaRecorrido:");
        System.out.println("¿ColaRecorrido está vacía? " + colaRecorrido.verificaVacia()); // Debe ser true

        for (int i = 1; i <= 5; i++) {
            System.out.println("Encolando en ColaRecorrido: " + i);
            colaRecorrido.encolar(i);
        }

        System.out.println("¿ColaRecorrido está vacía después de encolar? " + colaRecorrido.verificaVacia()); // Debe ser false

        System.out.println("Desencolando todos los elementos de ColaRecorrido:");
        while (!colaRecorrido.verificaVacia()) {
            System.out.println("Desencolando de ColaRecorrido: " + colaRecorrido.desencolar());
        }

        System.out.println("¿ColaRecorrido está vacía después de desencolar todo? " + colaRecorrido.verificaVacia()); // Debe ser true

        // Intento de desencolar en una cola vacía
        System.out.println("Intento de desencolar de una ColaRecorrido vacía: " + colaRecorrido.desencolar()); // Debería imprimir un mensaje de cola vacía

        // Pruebas con ColaCircular
        System.out.println("\nPruebas con ColaCircular:");
        System.out.println("¿ColaCircular está vacía? " + colaCircular.verificaVacia()); // Debe ser true

        for (int i = 1; i <= 5; i++) {
            System.out.println("Encolando en ColaCircular: " + i);
            colaCircular.encolar(i);
        }

        System.out.println("¿ColaCircular está vacía después de encolar? " + colaCircular.verificaVacia()); // Debe ser false

        System.out.println("Desencolando todos los elementos de ColaCircular:");
        while (!colaCircular.verificaVacia()) {
            System.out.println("Desencolando de ColaCircular: " + colaCircular.desencolar());
        }

        System.out.println("¿ColaCircular está vacía después de desencolar todo? " + colaCircular.verificaVacia()); // Debe ser true

        // Intento de desencolar en una cola vacía
        System.out.println("Intento de desencolar de una ColaCircular vacía: " + colaCircular.desencolar()); // Debería imprimir un mensaje de cola vacía
    }
}
