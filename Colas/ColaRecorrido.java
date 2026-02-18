package Colas;

public class ColaRecorrido {

    private int front, rear;
    private int[] cola = new int[10];

    // Constructor: Inicializa los indices
    public ColaRecorrido(int dato) {
        this.front = -1;
        this.rear = -1;
        this.cola = new int[dato];
    }

    // Constructor: Inicializa los indices sin modificar el arreglo "cola"
    public ColaRecorrido() {
        this.front = -1;
        this.rear = -1;
    }

    // Agrega un elemento al final de la cola
    public void encolar(int elemento) {
        // Verificamos si la cola está llena
        if (rear == cola.length - 1) {
            System.out.println("Cola llena");
        } else {
            // Incrementamos rear y agregamos el elemento al final del arreglo
            cola[++rear] = elemento;
        }
    }

    // Elimina y devuelve el elemento al frente de la cola
    public int desencolar() {
        // Verificamos si la cola está vacía
        if (rear == -1) {
            System.out.println("Cola vacía");
            return -1;
        } else {
            // Guardamos el elemento a devolver
            int elemento = cola[0];
            // Desplazamos todos los elementos una posición hacia la izquierda
            for (int i = 0; i < rear; i++) {
                cola[i] = cola[i + 1];
            }
            // Decrementamos rear
            rear--;
            return elemento;
        }
    }

    // Verifica si la cola está vacía
    public boolean verificaVacia() {
        return rear == -1;
    }
}
