package Throws;

public class Finally {
    static void procA(){
        try {
            System.out.println("Dentro de proc A");
            throw new
            RuntimeException("demo");  
        }
        finally{
        System.out.println("finally del procA");
    }
    }
    static void procB(){
        try {
            System.out.println("En B");
            return ;
        } finally {
            System.out.println("Finally B");
        }
    }
    static void procC(){
        try {
            System.out.println("En proceso C");
        } finally {
            System.out.println("Fnally C");
        }
    }
}
