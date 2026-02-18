import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class CompP2 {

    public static void main(String[] args) {
        // Definir los límites de las pruebas
        final int minN = 10000;
        final int maxN = 200000;
        final int inter = 10000;

        Random random = new Random();

        System.out.println("Comparación de consultas aleatorias (ArrayList vs LinkedList)");

        for (int N = minN; N <= maxN; N += inter) {
            // Inicializar las listas y llenarlas con datos
            ArrayList<Double> arrayList = new ArrayList<>();
            LinkedList<Double> linkedList = new LinkedList<>();

            for (int i = 0; i < N; i++) {
                double randomValue = random.nextDouble();
                arrayList.add(randomValue);
                linkedList.add(randomValue);
            }

            // Crear pos aleatorias para las consultas
            int[] pos = new int[N];
            for (int i = 0; i < N; i++) {
                pos[i] = random.nextInt(N);
            }

            // PRUEBA DE CONSULTAS EN ARRAYLIST
            long timeIni = System.currentTimeMillis();
            for (int i = 0; i < N; i++) {
                arrayList.get(pos[i]);
            }
            long timeFin = System.currentTimeMillis();
            System.out.println("ArrayList - Consultas para N=" + N + ": " + (timeFin - timeIni) + " ms");

            // PRUEBA DE CONSULTAS EN LINKEDLIST
            timeIni = System.currentTimeMillis();
            for (int i = 0; i < N; i++) {
                linkedList.get(pos[i]);
            }
            timeFin = System.currentTimeMillis();
            System.out.println("LinkedList - Consultas para N=" + N + ": " + (timeFin - timeIni) + " ms");

            System.out.println("-------------------------------------------------");
        }
    }
}
