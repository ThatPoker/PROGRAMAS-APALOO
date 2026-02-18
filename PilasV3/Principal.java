package PilasV3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        int tam=10;
        int i;
        Pilas miPila = new Pilas();
        Scanner sc2 = new Scanner(System.in);
        Scanner sc3 = new Scanner(System.in);
        int elec;
        do{ 
        System.out.println("Que quieres hacer?");
        System.out.println("1.-Tamaño de la pila (defecto: 10)\n2.-Push\n3.-Pop\n4.-Salir");
        elec=sc2.nextInt();
        switch (elec) {
            case 1 -> {
                Scanner sc =  new Scanner(System.in);
                System.out.println("Dame el tamaño de pila");
                tam = sc.nextInt();
                miPila = new Pilas(tam);
                System.out.println("El tamaño de la pilas es "+tam);
            }
            case 2 -> {
                int val;
                i=0;
                do {
                    System.out.println("Dame tu valor numero "+i);
                    try {
                        val=sc3.nextInt();
                        miPila.push(val);
                        i++;
                    }catch (InputMismatchException e) {
                        String basura = sc3.nextLine();
                        System.out.println(" ->"+basura+"<- no es un numero");
                    }
                } while (i<tam);
            }
            case 3 -> {
                if(miPila.pop()!=0){
                    System.out.println("El tope nuevo tope es"+miPila.pop());
                }else{
                    System.out.println(miPila.pop());
                }
            }
            default -> {
                System.out.println("Adios");
            }
            
        }
    }while(elec!=4);
    }
}