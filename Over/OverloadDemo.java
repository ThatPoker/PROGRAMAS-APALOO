package Over;

public class OverloadDemo {
    void test(){
        System.out.println("");
    }
    void test(int a, int b){
        System.out.println(a+" "+b);
    }
    void test(int a){
        System.out.println(a);
    }
}
