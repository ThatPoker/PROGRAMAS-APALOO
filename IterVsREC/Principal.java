package IterVsREC;

public class Principal {
    public static void main(String[] args) {
        Iteractivos iter = new Iteractivos();
        Recursivos recur = new Recursivos();
        System.out.println("Fac de 0 "+iter.factorial(1));
        System.out.println("Fac de 10 "+iter.factorial(10));
        System.out.println("Fac de 97 "+iter.factorial(97));
        System.out.println("Fac de 170 (max) "+iter.factorial(170));
        System.out.println("\n\nFac de 0 (recursivo) "+recur.factorial(1));
        System.out.println("Fac de 10 (recursivo) "+recur.factorial(10));
        System.out.println("Fac de 97 (recursivo) "+recur.factorial(97));
        System.out.println("Fac de 170 (max)(recursivo) "+recur.factorial(170));
        System.out.println("\n\nFibo de 0 "+iter.fibonacci(0));
        System.out.println("Fibo de 17 "+iter.fibonacci(17));
        System.out.println("Fibo de 40 "+iter.fibonacci(40));
        System.out.println("Fibo de max se traba en 2147483647");
        System.out.println("\n\nFibo de 0 (recursivo) "+recur.fibonacci(0));
        System.out.println("Fibo de 17 (recursivo) "+recur.fibonacci(17));
        System.out.println("Fibo de 40 (recursivo) "+recur.fibonacci(40));
        System.out.println("Fibo de max (recursivo) -> se traba en 2147483647");
        int n=10589;
        int[] arreglo=new int[n];
        for (int i = 0; i < n; i++){
            arreglo[i]=i+1;
        }
        long sumaEsperada=n*(n+1)/2;
        System.out.println("\n\nSuma esperada (max 46340)"+sumaEsperada);
        System.out.println("Suma de arreglos "+iter.sumaarreglo(arreglo));
        System.out.println("Suma de arreglos (recursivo)(max 10589) "+recur.sumaarreglo(arreglo,arreglo.length));
    }
}
