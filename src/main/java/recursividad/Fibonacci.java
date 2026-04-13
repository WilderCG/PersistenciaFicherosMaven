package recursividad;

public class Fibonacci {


    public static void main(String[] args) {
        int cantidad = 10;

        System.out.println("🐇 Fibonacci usando BUCLE (Iteración):");
        imprimirFibonacciBucle(cantidad);

        System.out.println("\n¡Secuencia completada!");

        System.out.println("Imprimiendo " + cantidad + " números puramente con recursividad:");
        imprimirFibonacci(1, cantidad, 0, 1);
    }

    public static void imprimirFibonacciBucle(int limite) {
        // En un bucle, NECESITAMOS variables que vayan cambiando (mutables)
        int actual = 0;
        int siguiente = 1;

        for (int paso = 1; paso <= limite; paso++) {
            System.out.print(actual + " ");

            // Calculamos el próximo número
            int elQueVieneDespues = actual + siguiente;

            // ¡Actualizamos las variables para la siguiente vuelta del bucle!
            actual = siguiente;
            siguiente = elQueVieneDespues;
        }
        System.out.println("\n¡Fin de la secuencia con bucle!");
    }

    /***
     Para que la propia función recursiva imprima la secuencia en orden sin usar ningún bucle for en el main,
     tenemos que cambiar el chip. Ya no podemos ir "hacia atrás" preguntando cuál es el número anterior.
     Tenemos que ir hacia adelante, pasándole a la función los números que llevamos calculados.
     A esto en programación se le llama Recursividad de Cola (Tail Recursion), y es súper útil.
     */

    // LA NUEVA FUNCIÓN RECURSIVA (Hacia adelante)
    public static void imprimirFibonacci(int pasoActual, int limite, int actual, int siguiente) {

        // 1. EL CASO BASE (Cuándo paramos)
        // Si el paso en el que estamos supera el límite que queríamos, se acabó.
        if (pasoActual > limite) {
            System.out.println("\n¡Fin de la secuencia!");
            return;
        }

        // Lo que hace la función en este paso: ¡Imprimir!
        System.out.print(actual + " ");

        // Calculamos cuál será el número que vendrá después
        int elQueVieneDespues = actual + siguiente;

        // 2 y 3. PASO RECURSIVO Y CONVERGENCIA
        // Nos llamamos a nosotros mismos avanzando un paso.
        // El número que era 'siguiente' ahora es el 'actual', y metemos el nuevo calculado.
        imprimirFibonacci(pasoActual + 1, limite, siguiente, elQueVieneDespues);
    }
}