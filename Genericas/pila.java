package Genericas;

public class pila <T> {
    private T[] arreglo;
    private int tope;

    public pila(int tamaño) {
        this.arreglo = (T[]) new Object[tamaño];
        this.tope = -1;
    }

    public void push(T valor) {
        if (tope < arreglo.length - 1) {
            tope++;
            arreglo[tope] = valor;
        } else
            System.err.println("La pila esta llena");
    }

    public T pop() {
        if (tope > -1) {
            T valor = arreglo[tope];
            tope--;
            return valor;
        } else {
            System.out.println("La pila esta vacia");
            return null;
        }
    }
    public boolean vacia(){
            return tope==-1;
    }
    public boolean llena(){
        return tope==arreglo.length-1;
    }
    public int getTamaño(){
        return tope+1;
    }
}
