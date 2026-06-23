package ABB;

public class ABBEnterosImpl implements ABBEnteros {
    private Nodo raiz;

    @Override
    public void agregar(int valor) {
        raiz = agregarRecursivo(raiz, valor);
    }

    private Nodo agregarRecursivo(Nodo actual, int valor) {

        // si el nodo es nuevo.
        if (actual == null) {
            return new Nodo(valor);
        }
        // como no se admiten repetidos, no entran valor que ya esten en el arbol.
        if (valor == actual.valor) {
            return actual;
        }
        // "actual" es la referencia al nodo visitado
        if (valor < actual.valor) {
            // si el valor ingresado es menor que el valor en el nodo, se lo asigna a "izquierda"
            actual.izquierdo = agregarRecursivo(actual.izquierdo, valor);
        } else {
            // si el valor ingresado es mayor que el valor en el nodo, se lo asigna a "derecha"
            actual.derecho = agregarRecursivo(actual.derecho, valor);
        }
        // devolvemos el nodo actual para mantener la estructura unida
        return actual;
    }

    @Override
    public boolean contiene(int valor) {
        // inicia la busqueda recursiva
        return contieneRecursivo(this.raiz, valor);
    }
    private boolean contieneRecursivo(Nodo actual, int valor) {
        // condicion de fin al llegar a la hoja
        if (actual == null) {
            return false;
        }
        // si se encuentra el valor
        if (valor == actual.valor) {
            return true;
        }
        // si no, bajamos por arista izquierda (si es menor)
        if (valor < actual.valor) {
            return contieneRecursivo(actual.izquierdo, valor);
        } else {
            // de lo contrario bajamos por arista derecha (si es mayor)
            return contieneRecursivo(actual.derecho, valor);
        }
    }

    @Override
    public boolean eliminar(int valor) {
        if (!contiene(valor)) {
            return false;
        }

        raiz = eliminarRecursivo(raiz, valor);
        return true;
    }

    private Nodo eliminarRecursivo(Nodo actual, int valor) {
        // siempre validamos que exista
        if (actual == null) {
            return null;
        }
        // empezamos las comparaciones hasta encontrarlo
        if (valor < actual.valor) {
            actual.izquierdo = eliminarRecursivo(actual.izquierdo, valor);
        } 
        else if (valor > actual.valor) {
            actual.derecho = eliminarRecursivo(actual.derecho, valor);
        } 
        // si lo encuentra:
        else {           
            // validamos si NO tiene hijo izquierdo
            if (actual.izquierdo == null) {
                return actual.derecho;
            }           
            // o NO tiene hijo derecho
            if (actual.derecho == null) {
                return actual.izquierdo;
            }
            // buscamos el sucesor que seria el siguiente InOrder, es decir el minimo de la rama derecha
            Nodo sucesor = minimoRecursivo(actual.derecho);           
            // reemplaza
            actual.valor = sucesor.valor;           
            // despues elimina el sucesor del lugar donde estaba
            actual.derecho = eliminarRecursivo(actual.derecho, sucesor.valor);
        }
        return actual;
    }

    @Override
    public int cantidad() {
        return cantidadRecursivo(raiz);
    }
    private int cantidadRecursivo(Nodo actual) {
        // si encontramos null devolvemos 0
        if (actual == null) {
            return 0;
        }
        // contamos el nodo actual y le sumamos 
        // de forma recursiva todos los nodos que sumen sus 
        // subárboles izquierdo y derecho
        return 1 + cantidadRecursivo(actual.izquierdo) + cantidadRecursivo(actual.derecho);
    }

    @Override
    public int altura() {
        return alturaRecursivo(raiz);
    }
    private int alturaRecursivo(Nodo actual) {
        // si esta vacío, la altura es 0
        if (actual == null) {
            return 0;
        }
        // calculamos la altura de ambas ramas
        int alturaIzq = alturaRecursivo(actual.izquierdo);
        int alturaDer = alturaRecursivo(actual.derecho);
        // comparamos alturas de subarboles y devolvemos
        //el mas alto (+1 que es el nodo donde estamos parados)
        if (alturaIzq > alturaDer) {
            return 1 + alturaIzq;
        } else {
            return 1 + alturaDer;
        }
    }

    @Override
    public int minimo() {
        //primero validamos que haya valores en el arbol
        if (raiz == null) {
            throw new IllegalStateException("El árbol está vacío");
        }
        //si hay valor/es llamamos al método recursivo y, al nodo que devuelve, le extraemos su valor
        return minimoRecursivo(raiz).valor;
    }
    private Nodo minimoRecursivo(Nodo actual) {
        // si ya no hay más nodos a la izquierda, este nodo actual es el menor de todos
        if (actual.izquierdo == null) {
            return actual;
        }
        // iteramos yendo siempre hasta la izquierda hasta que no haya mas valores
        return minimoRecursivo(actual.izquierdo);
    }

    @Override
    public int maximo() {
        //asi como en el minimo pero hacia el extremo derecho
        if (raiz == null) {
            throw new IllegalStateException("El árbol está vacío");
        }
        // llamamos al metodo recursico y seguimos comparando los nuevos valores
        return maximoRecursivo(raiz).valor;
    }
    private Nodo maximoRecursivo(Nodo actual) {
        // si no hay nada es por que actual es el valor maximo
        if (actual.derecho == null) {
            return actual;
        }
        //mientras pueda seguir bajando haciala dereche seguira la recursividad
        return maximoRecursivo(actual.derecho);
    }

    @Override
    public void mostrarInOrden() {
        mostrarInOrdenRecursivo(raiz);
        System.out.println();
    }

    private void mostrarInOrdenRecursivo(Nodo actual) {
        if (actual == null) {
            return; // condicion de corte
        }
        //seguimos todas las aristas a la izquierda hasta llegar a la hoja
        mostrarInOrdenRecursivo(actual.izquierdo);
        System.out.print(actual.valor + " ");     // concatenacion
        //seguimos todas las ramas derechas
        mostrarInOrdenRecursivo(actual.derecho);
    }

    @Override
    public void mostrarPreOrden() {
        // funciona similar a preorden pero con otro... orden
        mostrarPreOrdenRecursivo(raiz);
        System.out.println();
    }

    private void mostrarPreOrdenRecursivo(Nodo actual) {
        if (actual == null) {
            return;
        }
        // funciona similar a preorden pero con otro... orden
        System.out.print(actual.valor + " "); // concatenacion
        // bajamos primero por izquierda
        mostrarPreOrdenRecursivo(actual.izquierdo); 
        // bajamos por derecha
        mostrarPreOrdenRecursivo(actual.derecho);
    }

    @Override
    public void mostrarPostOrden() {
        mostrarPostOrdenRecursivo(raiz);
        System.out.println();
    }

    private void mostrarPostOrdenRecursivo(Nodo actual) {
        if (actual == null) {
            return;
        }
        mostrarPostOrdenRecursivo(actual.izquierdo);
        mostrarPostOrdenRecursivo(actual.derecho);
        System.out.print(actual.valor + " ");
    }

    public void agregarIterativo(int valor) {
        // primero validar si esta vacio y coloca el primer ingreso como raiz
        if (this.raiz == null) {
            this.raiz = new Nodo(valor);
            return; 
        }
        // tomamos el valor ingresado y el anterior, 
        // pero lo inicializamos como null ya que el valor vaiz no tendria padre
        Nodo actual = this.raiz; 
        Nodo padre = null;
        // entra al while si no el arbol no esta vacio (al menos un elemento raiz)
        while (actual != null) {
            
            // antes de que siga bajando en el arbol guardamos actual en padre, 
            // asi al bajar "padre" siembre sera el valor del nodo anterior
            padre = actual;
            // si ya existe, interrumpimos el método entero
            if (valor == actual.valor) {
                return; 
            }
            // elegimos por que arista debe continuar la busqueda de lugar para el valor ingresado
            // no hay chance de >= o <= por q validamos ANTES que no sea repetido
            if (valor < actual.valor) {
                actual = actual.izquierdo;
            } else {
                actual = actual.derecho;
            }
        }
        // por ultimo cuando no puedaa bajar mas se vuelve a comparar para asiganle su rama
        if (valor < padre.valor) {
            padre.izquierdo = new Nodo(valor);
        } else {
            padre.derecho = new Nodo(valor);
        }
    }

    public boolean enRango (int desde, int hasta) {
        //si esta vacio lo considera que no esta en rango
        if (this.raiz == null) {
            return false;
        }
        // llamamos metodos que implementamos en el ejercicio 4
        return minimo() >= desde && maximo() <= hasta;
    }
}