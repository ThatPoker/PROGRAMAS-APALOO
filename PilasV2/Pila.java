package PilasV2;
public class Pila {
    private int [] a = new int[10];
    private int tope;
    
    public Pila() {
        this.tope = -1;
    }

    public Pila(int N) {
        this.a= new int[N];
        this.tope = -1;
    }
    public void push (int elem){
        if (tope == 9){
            System.out.println("Esta llena la pila");
        }
        tope++;
        a[tope]=elem;
    }
    public int pop(){
        if(tope>-1){
            int Valor = a[tope];
            tope--;
            return Valor;
        }else{
            System.out.println("La pila esta vacia");
            return 0;
            
        }
    }
}

