package ABB; // Acordate de borrar esta línea si decidiste trabajar sin paquetes en VSCode

public class PruebaRecorridos {
    public static void main(String[] args) {
        // Instanciamos el árbol
        ABBEnterosImpl arbol = new ABBEnterosImpl();

        System.out.println("--- CONSTRUYENDO EL ÁRBOL ---");
        /* * Vamos a armar este árbol perfectamente balanceado:
         * * 50
         * /    \
         * 30      70
         * /  \    /  \
         * 20   40  60   80
         */

        arbol.agregarIterativo(50); // Raíz
        arbol.agregarIterativo(30);
        arbol.agregarIterativo(70);
        arbol.agregarIterativo(20);
        arbol.agregarIterativo(40);
        arbol.agregarIterativo(60);
        arbol.agregarIterativo(80);

        System.out.println("Árbol construido con éxito.\n");

        // ==========================================
        // 1. IN-ORDEN (Izquierda -> Raíz -> Derecha)
        // ==========================================
        System.out.println("1. Recorrido IN-ORDEN:");
        System.out.println("   Esperado: 20 30 40 50 60 70 80");
        System.out.print("   Obtenido: ");
        arbol.mostrarInOrden();
        System.out.println("\n--------------------------------------------------");

        // ==========================================
        // 2. PRE-ORDEN (Raíz -> Izquierda -> Derecha)
        // ==========================================
        System.out.println("2. Recorrido PRE-ORDEN:");
        System.out.println("   Esperado: 50 30 20 40 70 60 80");
        System.out.print("   Obtenido: ");
        arbol.mostrarPreOrden();
        System.out.println("\n--------------------------------------------------");

        // ==========================================
        // 3. POST-ORDEN (Izquierda -> Derecha -> Raíz)
        // ==========================================
        System.out.println("3. Recorrido POST-ORDEN:");
        System.out.println("   Esperado: 20 40 30 60 80 70 50");
        System.out.print("   Obtenido: ");
        arbol.mostrarPostOrden();
        System.out.println("\n--------------------------------------------------");
    }
}
