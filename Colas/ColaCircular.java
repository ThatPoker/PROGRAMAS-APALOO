package Colas;

public class ColaCircular {

    int front, rear, tamano;
    int[] cola = new int[10];

    // Constructor: Inicializa los indices
    public ColaCircular(int tamano) {
        this.front = -1;
        this.rear = -1;
        this.tamano=tamano;
        this.cola = new int[tamano];
    }

    // Constructor: Inicializa los indices sin modificar el arreglo "cola"
    public ColaCircular() {
        this.front = -1;
        this.rear = -1;
        this.tamano=10;
    }

    // Agrega un elemento al final de la cola
    public void encolar(int elemento) {
        // Verificamos si la cola está llena
        if ((rear + 1) % tamano == front) {
            System.out.println("Cola llena");
        } else {
            // Incrementamos rear circularmente y agregamos el elemento
            rear = (rear + 1) % tamano;
            cola[rear] = elemento;
            // Si la cola estaba vacía, inicializamos front
            if (front == -1) {
                front = rear;
            }
        }
    }

    // Elimina y devuelve el elemento al frente de la cola
    public int desencolar() {
        // Verificamos si la cola está vacía
        if (front == -1) {
            System.out.println("Cola vacía");
            return -1;
        } else {
            // Guardamos el elemento a devolver
            int elemento = cola[front];
            // Si solo queda un elemento, reiniciamos los índices
            if (front == rear) {
                front = rear = -1;
            } else {
                // Incrementamos front circularmente
                front = (front + 1) % tamano;
            }
            return elemento;
        }
    }

    // Verifica si la cola está vacía
    public boolean verificaVacia() {
        return front == -1;
    }
}
