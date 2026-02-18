package IterVsREC;

public class Recursivos {
    public double factorial (int n){
        if (n==0||n==1){
            return 1;
        }
        return n*factorial(n-1);
    }
    public long fibonacci(int n){
        if(n<=1){
            return n;
        }
        return fibonacci(n-1)+fibonacci(n-2);
    }
    public long sumaarreglo(int[] arreglo,int n){
        if(n<=0){
        return 0;
        }
        return arreglo[n-1]+sumaarreglo(arreglo, n-1);
    }
    public long maximoarreglo(int[] arreglo,int n){
        if(n==1){
            return arreglo[0];
        }
        return Math.max(arreglo[n-1], maximoarreglo(arreglo, n-1));
    }

}
