package Division_Arreglos;

import java.util.Random;

public class Arreglos {
    final static int N = 100;
    private int [] A = new int [N];
    private int [] B = new int [N];
    private int [] C = new int [N];
    Arreglos(){
        int i;  Random r = new Random();
        for(i=0;i<N; i++){
            A [i]=r.nextInt(20);
            B [i]=r.nextInt(20);
        }
    }
    void Division(){
        int i;
        for (i = 1; i < N; i++) {
            C[i]=A[i]/B[i];
            System.out.println(i+" "+C[i]+"="+A[i]+"/"+B[i]);
        }
    }
}
