package IterVsREC;

public class Iteractivos {
    public double factorial(int n){
        double resultado=1;
        for (int i=1;i<=n;i++){
            resultado*=i;
        }
        return resultado;
    }
    public long fibonacci(int n){
        if(n<=1){
            return n;
        }
        long a= 0, b=1,temp;
        for(int i=2;i<=n;i++){
            temp=a+b;
            a=b;
            b=temp;
        }
        return b;
    }
    public long sumaarreglo(int [] arreglo){
        long suma=0;
        for (int num : arreglo){
            suma+=num;
        }
        return suma;
    }
    public long maximoarreglo(int [] arreglo){
        int max=arreglo[0];
        for (int num : arreglo){
            if (num>max){
                max=num;
            }
        }
        return max;
    }

}
