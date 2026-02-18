package aRBOLES;

class Nodo {
    Character dato;
    Nodo izquierdo;
    Nodo derecho;

    public Nodo(char dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}

class Arbol {
    private Nodo raiz;
    private int indice;

    public Arbol(String s) {
        indice = 0;
        raiz = construir(s);
    }

    public Arbol() {
        raiz = null;
    }

    private Nodo construir(String s) {

        if (indice >= s.length()) {
            return null;
        }
        char c = s.charAt(indice);
        if (c == ',' || c == ')') {
            return null;
        }
        Nodo nodo = new Nodo(c);
        indice++;
        if (indice < s.length() && s.charAt(indice) == '(') {
            indice++;
            nodo.izquierdo = construir(s);
            if (indice < s.length() && s.charAt(indice) == ',') {
                indice++;
            }
            nodo.derecho = construir(s);
            if (indice < s.length() && s.charAt(indice) == ')') {
                indice++;
            }
        }
        return nodo;
    }

    public void insertarABB(char dato) {
        raiz = insertarABB(raiz, dato);
    }

    private Nodo insertarABB(Nodo a, char dato) {
        if (a == null) {
            return new Nodo(dato);
        }

        if (dato < a.dato) {
            a.izquierdo = insertarABB(a.izquierdo, dato);
        } else if (dato > a.dato) {
            a.derecho = insertarABB(a.derecho, dato);
        }

        return a;
    }

    private void preOrden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preOrden(nodo.izquierdo);
            preOrden(nodo.derecho);
        }
    }

    public void preOrden() {
        preOrden(raiz);
    }

    private void enOrden(Nodo a) {
        if (a == null) {
            return;
        }
        enOrden(a.izquierdo);
        System.out.print(a.dato + " ");
        enOrden(a.derecho);
    }

    public void enOrden() {
        enOrden(raiz);
    }

    private void postOrden(Nodo nodo) {
        if (nodo != null) {
            postOrden(nodo.izquierdo);
            postOrden(nodo.derecho);
            System.out.print(nodo.dato + " ");
        }
    }

    public void postOrden() {
        postOrden(raiz);
    }

    private Nodo clonar(Nodo a) {
        if (a == null) {
            return null;
        }
        Nodo b = new Nodo(a.dato);
        b.derecho = clonar(a.derecho);
        b.izquierdo = clonar(a.izquierdo);
        return b;
    }

    public Arbol clonar() {
        Arbol nuevo = new Arbol();
        nuevo.raiz = clonar(raiz);
        return nuevo;
    }

    private int contarNodos(Nodo a) {
        if (a == null) {
            return 0;
        }
        return 1 + contarNodos(a.izquierdo) + contarNodos(a.derecho);
    }

    public int contarNodos() {
        return contarNodos(raiz);
    }

    private int sumaNodo(Nodo a) {
        if (a == null) {
            return 0;
        }
        return a.dato - '0' + sumaNodo(a.derecho) + sumaNodo(a.izquierdo);
    }

    public int sumaNodo() {
        return sumaNodo(raiz);
    }

    private int altura(Nodo a) {
        if (a == null) {
            return 0;
        }
        int ai = altura(a.izquierdo);
        int ad = altura(a.derecho);
        return (ai > ad ? ai : ad) + 1;
    }

    public int altura() {
        return altura(raiz);
    }

    private int contarHojas(Nodo a) {
        if (a == null) {
            return 0;
        }
        if (a.izquierdo == null && a.derecho == null) {
            return 1;
        }
        return contarHojas(a.izquierdo) + contarHojas(a.derecho);
    }

    public int contarHojas() {
        return contarHojas(raiz);
    }

    private int intermedios(Nodo a) {
        if (a == null) {
            return 0;
        }
        if (a.izquierdo == null && a.derecho == null) {
            return 0;
        }
        return 1 + intermedios(a.izquierdo) + intermedios(a.derecho);
    }

    public int intermedios() {
        return intermedios(raiz);
    }

    private int pares(Nodo a) {
        if (a == null) {
            return 0;
        }
        if ((a.dato - '0') % 2 == 0) {
            return 1 + pares(a.izquierdo) + pares(a.derecho);
        }
        return pares(a.izquierdo) + pares(a.derecho);
    }

    public int pares() {
        return pares(raiz);
    }

    private int sumaHojas(Nodo a) {
        if (a == null) {
            return 0;
        }
        if (a.izquierdo == null && a.derecho == null) {
            return 1 + sumaHojas(a.izquierdo) + sumaHojas(a.derecho);
        }
        return sumaHojas(a.izquierdo) + sumaHojas(a.derecho);
    }

    public int sumaHojas() {
        return sumaHojas(raiz);
    }

    private void imprimirHojas(Nodo a) {
        if (a == null) {
            return;
        }

        imprimirHojas(a.izquierdo);

        imprimirHojas(a.derecho);

        if (a.izquierdo == null && a.derecho == null) {
            System.out.print(a.dato + " ");
        }
    }

    public void imprimirHojas() {
        imprimirHojas(raiz);
    }

    public void borraRaiz() {

        if (raiz == null) {
            return;
        }

        // Caso 1: solo derecho
        if (raiz.izquierdo == null) {
            raiz = raiz.derecho;
            return;
        }

        // Caso 2: solo izquierdo
        if (raiz.derecho == null) {
            raiz = raiz.izquierdo;
            return;
        }

        // Caso 3: tiene ambos hijos
        Nodo nuevaRaiz = raiz.izquierdo;

        Nodo aux = nuevaRaiz;

        // buscar el más derecho del subárbol izquierdo
        while (aux.derecho != null) {
            aux = aux.derecho;
        }

        // colgar el subárbol derecho ahí
        aux.derecho = raiz.derecho;

        raiz = nuevaRaiz;
    }

    private Nodo buscaYBorraABB(Nodo a, char x) {

        if (a == null) {
            return null;
        }

        if (x < a.dato) {
            a.izquierdo = buscaYBorraABB(a.izquierdo, x);
        } else if (x > a.dato) {
            a.derecho = buscaYBorraABB(a.derecho, x);
        } else {
            // 🔴 Encontramos el nodo

            // Caso 1: hoja
            if (a.izquierdo == null && a.derecho == null) {
                return null;
            }

            // Caso 2: un solo hijo
            if (a.izquierdo == null) {
                return a.derecho;
            }

            if (a.derecho == null) {
                return a.izquierdo;
            }

            // Caso 3: dos hijos
            Nodo sucesor = minimo(a.derecho);
            a.dato = sucesor.dato;
            a.derecho = buscaYBorraABB(a.derecho, sucesor.dato);
        }

        return a;
    }

    private Nodo minimo(Nodo a) {
        if (a.izquierdo == null) {
            return a;
        }
        return minimo(a.izquierdo);
    }

    public void buscaYBorraABB(char x) {
        raiz = buscaYBorraABB(raiz, x);
    }

    private boolean esABB(Nodo a, char min, char max) {
        if (a == null) {
            return true;
        }
        if (a.dato <= min || a.dato >= max) {
            return false;
        }
        return esABB(a.izquierdo, min, a.dato) && esABB(a.derecho, a.dato, max);
    }

    public boolean esABB() {
        return esABB(raiz, Character.MIN_VALUE, Character.MAX_VALUE);
    }

    private int nodosNivel(Nodo a, int nivel) {
        if (a == null) {
            return 0;
        }

        if (nivel == 1) {
            return 1;
        }

        return nodosNivel(a.izquierdo, nivel - 1) +
                nodosNivel(a.derecho, nivel - 1);
    }

    public int nodosNivel(int nivel) {
        return nodosNivel(raiz, nivel);
    }

    public boolean esDegenerado() {
        return esDegenerado(raiz);
    }

    private boolean esDegenerado(Nodo a) {

        if (a == null) {
            return false;
        }

        if (a.izquierdo != null && a.derecho != null) {
            return false;
        }

        if (a.izquierdo == null && a.derecho == null) {
            return true;
        }

        if (a.izquierdo != null) {
            return esDegenerado(a.izquierdo);
        } else {
            return esDegenerado(a.derecho);
        }
    }

    private void imprimirEnhebrado(Nodo a) {

        if (a == null) {
            return;
        }

        imprimirEnhebrado(a.izquierdo);

        System.out.print(a.dato + " -> ");

        imprimirEnhebrado(a.derecho);
    }

    public void imprimirEnhebrado() {
        imprimirEnhebrado(raiz);
    }

}
