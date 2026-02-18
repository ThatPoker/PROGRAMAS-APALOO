package Pilas;

public class Principal {
    public static void main(String[] args) {

        Pila miPila=new Pila();
        int res = miPila.evaluacadenapostfija("623+-382/+*2^3+");

        System.out.println(res);
        System.out.println("el resultado de la evaluacion es "+res);

    }
}