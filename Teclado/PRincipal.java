package Teclado;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PRincipal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero");
        int dato=0;
        boolean salida=false;
        while(salida == false){
        try {
            dato = sc.nextInt();
            salida = true;
        } catch (InputMismatchException e) {
            String basura = sc.nextLine();
            System.out.println(basura+" no es numero");
        }
        }
        System.out.println("El numero que escribiste es " +dato);
    }
}
