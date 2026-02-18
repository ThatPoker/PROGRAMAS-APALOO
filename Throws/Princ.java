package Throws;

public class Princ {
    public static void main(String[] args) {
        try {
            procA();
        } catch (Exception e) {
            System.out.println("Excepsion capturada");
        }
        procB();
        procC();
    }
}
