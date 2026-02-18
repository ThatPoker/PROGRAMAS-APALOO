package ListaDinamica;
//Paso 1: Construir una clase Nodo
class Nodo {
    int dato;
    Nodo sigte;

    public Nodo(int dato) {
        this.dato = dato;
        this.sigte = null;
    }
    // Método para imprimir la lista
    public void imprimirLista() {
        Nodo actual = this;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.sigte;
        }
        System.out.println();
    }
}