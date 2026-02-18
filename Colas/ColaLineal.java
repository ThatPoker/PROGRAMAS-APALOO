package Colas;

public class ColaLineal {

    private int front, rear;
    private int[] cola = new int[10];

    // Constructor: Inicializa los indices
    public ColaLineal(int dato) {
        this.front = -1;
        this.rear = -1;
        this.cola = new int[dato];
    }

    // Constructor: Inicializa los indices sin modificar el arreglo "cola"
    public ColaLineal() {
        this.front = -1;
        this.rear = -1;
    }

    // Agrega un elemento al final de la cola
    public void encolar(int ele) {
        // Si la cola está llena, no se puede agregar más elementos
        if (rear >= cola.length - 1) {
            System.out.println("Cola LLena");
        } else {
            // Si la cola está vacía, se inicializa front
            if (front == -1) {
                front++;
            }
            // Incrementamos rear y agregamos el elemento
            cola[++rear] = ele;
        }
    }

    // Elimina y devuelve el elemento al frente de la cola
    public int desencolar() {
        // Si la cola está vacía, no hay nada que desencolar
        if (front == -1) {
            System.err.println("Cola vacía");
            return -1;
        } else {
            // Guardamos el elemento a devolver
            int elemento = cola[front];
            // Si solo queda un elemento, se reinician los índices
            if (front == rear) {
                front = rear = -1;
            } else {
                // Incrementamos front para apuntar al siguiente elemento
                front++;
            }
            return elemento;
        }
    }

    //Verifica si la cola esta vacia
    public boolean verificaVacia() {
        return rear == -1;
    }

}
