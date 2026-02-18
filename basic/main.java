package basic;

import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {

        String V = JOptionPane.showInputDialog("Cuantas Ventas:");
        int ventas = Integer.parseInt(V);
        double aux = 0;
        while (ventas <= 0) {
            V = JOptionPane.showInputDialog("Error, Ingrese un numero valido de ventas:");
            ventas = Integer.parseInt(V);
        }
        while (ventas > 0) {
            String monto = JOptionPane.showInputDialog("Ingrese el monto de la venta:");
            double montoVenta = Double.parseDouble(monto);
            montoVenta = montoVenta + aux;
            aux = montoVenta;
            ventas--;
        }
        System.out.println("El monto total de las ventas es: " + aux);
    }
}