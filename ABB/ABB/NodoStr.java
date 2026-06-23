package ABB;
//creamos un nuevo nodo que acepte str como valor
//y que guarde cantidad de apariciones
public class NodoStr {
    String palabra;
    int cantidadDeApariciones;
    NodoStr izquierdo;
    NodoStr derecho;
// constructor
    public NodoStr(String palabra) {
        this.palabra = palabra;
        this.cantidadDeApariciones = 1;
        this.izquierdo = null;
        this.derecho = null;
    }
}
