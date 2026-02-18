import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class CompP1 {

    public static void main(String[] args) {
        // Definir los límites de las pruebas
        final int minN = 10000;
        final int maxN = 200000;
        final int inter = 10000;

        Random rdom = new Random();

        System.out.println("Comparación de inserciones y eliminaciones (ArrayList vs LinkedList)");

        for (int N = minN; N <= maxN; N += inter) {
            // Inicializar las listas
            ArrayList<Double> arrayList = new ArrayList<>();
            LinkedList<Double> linkedList = new LinkedList<>();

            // PRUEBA DE INSERCIÓN EN ARRAYLIST
            long tmIni = System.currentTimeMillis();
            for (int i = 0; i < N; i++) {
                arrayList.add(0, rdom.nextDouble());
            }
            long tmFin = System.currentTimeMillis();
            System.out.println("ArrayList - Inserciones para N=" + N + ": " + (tmFin - tmIni) + " ms");

            // PRUEBA DE ELIMINACIÓN EN ARRAYLIST
            tmIni = System.currentTimeMillis();
            while (!arrayList.isEmpty()) {
                arrayList.remove(0);
            }
            tmFin = System.currentTimeMillis();
            System.out.println("ArrayList - Eliminaciones para N=" + N + ": " + (tmFin - tmIni) + " ms");

            // PRUEBA DE INSERCIÓN EN LINKEDLIST
            tmIni = System.currentTimeMillis();
            for (int i = 0; i < N; i++) {
                linkedList.addFirst(rdom.nextDouble());
            }
            tmFin = System.currentTimeMillis();
            System.out.println("LinkedList - Inserciones para N=" + N + ": " + (tmFin - tmIni) + " ms");

            // PRUEBA DE ELIMINACIÓN EN LINKEDLIST
            tmIni = System.currentTimeMillis();
            while (!linkedList.isEmpty()) {
                linkedList.removeFirst();
            }
            tmFin = System.currentTimeMillis();
            System.out.println("LinkedList - Eliminaciones para N=" + N + ": " + (tmFin - tmIni) + " ms");

            System.out.println("-------------------------------------------------");
        }
    }
}
