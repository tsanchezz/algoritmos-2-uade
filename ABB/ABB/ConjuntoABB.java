package ABB;

public class ConjuntoABB {

    // estructura del Nodo
    private class Nodo {
        int valor;
        Nodo izquierdo;
        Nodo derecho;
        
        public Nodo(int valor) { 
            this.valor = valor; 
        }
    }
    
    private Nodo raiz;

    public void agregar(int valor) {
        raiz = agregarRecursivo(raiz, valor);
    }

    private Nodo agregarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }              
        if (valor < actual.valor) {
            actual.izquierdo = agregarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.valor) {
            actual.derecho = agregarRecursivo(actual.derecho, valor);
        }      
        
        // si valor == actual.valor, se ignora 
        return actual;
    }

    public boolean eliminar(int valor) {
        // re usamos el metodo contiene()
        if (!contiene(valor)) {
            return false; 
        }
        raiz = eliminarRecursivo(raiz, valor);
        return true;
    }

    private Nodo eliminarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return null;
        }
        if (valor < actual.valor) {
            actual.izquierdo = eliminarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.valor) {
            actual.derecho = eliminarRecursivo(actual.derecho, valor);
        } else {
            if (actual.izquierdo == null) {
                return actual.derecho;
            }
            if (actual.derecho == null) {
                return actual.izquierdo;
            }
            actual.valor = buscarMinimo(actual.derecho);
            actual.derecho = eliminarRecursivo(actual.derecho, actual.valor);
        }
        return actual;
    }

    // este metodo es auxiliar a eliminacion()
    private int buscarMinimo(Nodo actual) {
        if (actual.izquierdo == null) {
            return actual.valor;
        } else {
            return buscarMinimo(actual.izquierdo);
        }
    }
    public boolean contiene(int valor) {
        return contieneRecursivo(raiz, valor);
    }
    private boolean contieneRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return false;
        }
        if (actual.valor == valor) {
            return true;
        }
        if (valor < actual.valor) {
            return contieneRecursivo(actual.izquierdo, valor);
        } else {
            return contieneRecursivo(actual.derecho, valor);
        }
    }
    public int cantidad() {
        return cantidadRecursivo(raiz);
    }

    private int cantidadRecursivo(Nodo actual) {
        if (actual == null) {
            return 0;
        }
        return 1 + cantidadRecursivo(actual.izquierdo) + cantidadRecursivo(actual.derecho);
    }

    public int elegir() {
        if (raiz == null) {
            throw new IllegalStateException("El conjunto está vacío");
        }
        return raiz.valor;
    }
    public ConjuntoABB interseccion(ConjuntoABB otro) {
        ConjuntoABB resultado = new ConjuntoABB();
        interseccionarNodos(this.raiz, otro, resultado);
        return resultado;
    }
    private void interseccionarNodos(Nodo actual, ConjuntoABB otro, ConjuntoABB resultado) {
        if (actual == null) {
            return;
        }       
        if (otro.contiene(actual.valor)) {
            resultado.agregar(actual.valor);
        }      
        interseccionarNodos(actual.izquierdo, otro, resultado);
        interseccionarNodos(actual.derecho, otro, resultado);
    }
}