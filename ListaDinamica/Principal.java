package ListaDinamica;

public class Principal {
    public static void main(String[] args) {
        // Paso 2: Crear nodo p
        Nodo p = new Nodo(10);

        // Paso 3: Crear nodo q y enlazarlo a p
        Nodo q = new Nodo(20);
        q.sigte = p;

        // Paso 4: Cambiar referencia de p al inicio (q)
        p = q;

        // Paso 5: Imprimir los valores
        System.out.println("Lista después del primer cambio:");
        p.imprimirLista();

        // Paso 6: Agregar el valor 30
        Nodo r = new Nodo(30);
        r.sigte = p;
        p = r;

        // Imprimir los valores nuevamente
        System.out.println("Lista después de agregar 30:");
        p.imprimirLista();
    }
}
