package Pilas;

public class Pila {
    private int [] a = new int [10];
    private int tope;

    public Pila() {
        this.tope = -1;
    }

    public Pila(int N) {
        this.a= new int [N];
        this.tope = -1;
    }
    public void push  (int elem){
        if (tope == a.length-1){
            System.out.println("Esta llena la pila");
        }else
        a[++tope]=elem;
        
    }
    public int pop(){
        if(tope>-1){
            return a[tope--];
        }else{
            System.out.println("La pila esta vacia");
            return -1;

        }
       
        }
        public int evaluacadenapostfija(String opera){
            int i,res;
            Pila pilasum= new Pila();
            for (i = 0; i < opera.length(); i++) {
                char letra=opera.charAt(i);
                if((letra=='+')||(letra=='-')||(letra=='*')||(letra=='/')||(letra=='^')){
                    System.out.println("OPERADOR "+letra);
                    int dato2 = pilasum.pop(),dato1 = pilasum.pop();
                    switch(letra){
                        case '+' -> pilasum.push(dato1+dato2);
                        case '-' -> pilasum.push(dato1-dato2);
                        case '/' -> pilasum.push(dato1/dato2);
                        case '*' -> pilasum.push(dato1*dato2);
                        case '^' -> {
                            res=(int)(Math.pow(dato1, dato2));
                            pilasum.push(res);
                        }
                    }
                }
                else{
                
                int numer=Character.getNumericValue(letra);
                System.out.println("OPERANDO " + numer);
                pilasum.push(numer);
                }
                                
            }

            return pilasum.pop();
        }

    }
     
