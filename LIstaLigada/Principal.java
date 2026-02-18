package LIstaLigada;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        CListaLigadaSE nodo1 = new CListaLigadaSE();
        int op;
        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);
        do {
            System.out.println("\n\tElige que hacer \n");
            System.out.println("1.- Añadir un dato al principio\n");
            System.out.println("2.- Eliminar el primer dato\n");
            System.out.println("3.- Dada un posicion obtener un dato\n");
            System.out.println("4.- Dado un dato obtener una posicion\n");
            System.out.println("5.- Imprime la lista\n");
            System.out.println("6.- Elimina la lista\n");
            System.out.println("7.- Muestra el numero de elementos en la lista\n\n\t8.- Salir\n");
            op = sc.nextInt();
            System.out.println("--------------------------------------------------------------");
            switch (op) {
                case 1 -> {
                    System.out.println("Dime el dato a agregar\n");
                    double dato = sc2.nextDouble();
                    nodo1.añadirAlPrincipio(dato);
                }
                case 2 -> {
                    if(nodo1.vacia()==false)
                    System.out.println("\n\tEl dato eliminado es "+nodo1.eliminardelprincipio());
                    else
                    System.out.println("\n\tLa pila esta vacia");

                }
                case 3 -> {
                    System.out.println("\t\nDime la posicion a buscar\n");
                    int dato = sc2.nextInt();
                    System.out.println("El dato solicitado es "+nodo1.obtener(dato));
                }
                case 4 -> {
                    System.out.println("\n\tDime el dato a buscar\n");
                    double dato = sc2.nextDouble();
                    System.out.println("La posicion del dato a buscar es "+nodo1.buscar(dato));
                }
                case 5 -> {
                    nodo1.imprimir();
                }
                case 6 -> {
                    nodo1.eliminalista();
                }
                case 7 -> {
                    System.out.println("\n\tEl numero de elementos es "+nodo1.getElementos());
                }
                case 8 -> {
                    System.out.println("\nAdios");
                }
                default -> {
                    System.out.println("\nOpcion invalida");
                }
            }
        } while (op != 8);
    }
}
