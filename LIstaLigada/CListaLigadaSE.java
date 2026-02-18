package LIstaLigada;

public class CListaLigadaSE {
    //Nodo que indica inicio de la lista
    private Nodo p;
    //Numero de elementos
    private int nElementos;

    public CListaLigadaSE(){
        this.p=null;
        this.nElementos=0;
    }
    private class Nodo{ 
        double dato;
        Nodo sigte;
        Nodo(double dato){
            this.dato=dato;
            this.sigte=null;
        }
    }
    //1
    public void añadirAlPrincipio(double dato){
        Nodo NodoNuevo= new Nodo(dato);
        NodoNuevo.sigte = p;
        p=NodoNuevo;
        nElementos++;
    }
    //2
    public double eliminardelprincipio(){
        double dato=p.dato;
        p=p.sigte;
        nElementos--;
        return dato;
    }
    //3
    public double obtener(int posicion){
        if (posicion<0||posicion>nElementos) {
            throw new IndexOutOfBoundsException("Posicion invalida");
        }
        Nodo actual=p;
<<<<<<< HEAD
        for(int i=0;i<posicion-1;i++ ){
=======
        for(int i=0;i<posicion;i++ ){
>>>>>>> b1aa2ee8bf769acb7291c2d2b5a748e158d95d40
            actual=actual.sigte;
        }
        return actual.dato;
    }
    //4
    public int buscar(double dato){
        Nodo actual=p;
        int posicion=0;
        while (actual!=null){
            if(actual.dato==dato){
                return posicion+1;
            }
            actual=actual.sigte;
            posicion++;
        }
        System.out.println("Valor no encontrado");
        return -1;
    }
    //5
    public void imprimir(){
        Nodo actual=p;
        int i=0;
        while (actual!=null){
            i++;
            System.out.println("\n\tDato "+i+"-> "+actual.dato);
            actual=actual.sigte;
        }
        System.out.println("\n\t Fin de la lista");
    }
    //6
    public void eliminalista(){
        while (p!=null){
            p=p.sigte;
        }
        nElementos=0;
    }
    //7
    public int getElementos() {
        return nElementos;
    }
    public boolean vacia () {
        return p==null;
    }
}
