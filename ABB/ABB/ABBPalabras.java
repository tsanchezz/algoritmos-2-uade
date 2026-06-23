package ABB;

public class ABBPalabras {
    private NodoStr raiz;
    public void agregar(String palabra) {
        // primero pasamos todas las letras a minuscula para que no afecte el registro 
        // (no se si podiamos usar el metodo de java)
        raiz = agregarRecursivo(raiz, palabra.toLowerCase());
    }
    private NodoStr agregarRecursivo(NodoStr actual, String palabra) {
        // igual que con numeros el valor ahora es un string
        if (actual == null) {
            return new NodoStr(palabra);
        }
        // comparamos la palabre entrante con la del nodo
        int comparacion = palabra.compareTo(actual.palabra);
        if (comparacion == 0) {
            // si coincide, sumamos una aparicion
            actual.cantidadDeApariciones++;
        } else if (comparacion < 0) {
            // bajamos primero por izquierda
            actual.izquierdo = agregarRecursivo(actual.izquierdo, palabra);
        } else {
            // bajamos luego por derecha
            actual.derecho = agregarRecursivo(actual.derecho, palabra);
        }
        return actual;
    }
    public void mostrarIndice() {
        mostrarInOrden(raiz);
    }
    private void mostrarInOrden(NodoStr actual) {
        if (actual == null) {
            return;
        }
        //usamos los metodos de ejercicios anteriores
        mostrarInOrden(actual.izquierdo); 
        // imprimimo en el formato de la consigna
        System.out.println(actual.palabra + " -> " + actual.cantidadDeApariciones);    
        mostrarInOrden(actual.derecho);
    }
}