package recursividad;

public class Factorial {

    public static void main(String[] args) {
        int numero = 5;

        System.out.println("Calculando factorial de " + numero + " con BUCLE:");
        int resultadoBucle = factorialBucle(numero);
        System.out.println("Resultado Bucle: " + resultadoBucle);

        System.out.println("\n--------------------------------------------------\n");

        System.out.println("Calculando factorial de " + numero + " con RECURSIVIDAD:");
        int resultadoRecursivo = factorialRecursivo(numero);
        System.out.println("Resultado Recursivo: " + resultadoRecursivo);
    }

    // 1. EL ENFOQUE ITERATIVO (Con Bucle)
    public static int factorialBucle(int n) {
        int resultado = 1; // Variable de estado (lo que queremos evitar en recursividad)
        for (int i = 1; i <= n; i++) {
            resultado = resultado * i;
        }
        return resultado;
    }

    // 2. EL ENFOQUE RECURSIVO (La magia matemática)
    public static int factorialRecursivo(int n) {

        // PILAR 1: El Caso Base (¡El fondo del pozo!)
        // El factorial de 1 es 1. Aquí paramos de escarbar.
        if (n == 1) {
            System.out.println("   [CASO BASE] Llegamos al 1. Devolvemos 1 hacia arriba.");
            return 1;
        }

        // Chivato para ver cómo "bajamos"
        System.out.println("   Bajando: Pausamos el " + n + ", y llamamos a factorial(" + (n - 1) + ")");

        // PILAR 2 y 3: Paso Recursivo y Convergencia
        // Guardamos el resultado de la llamada en una variable temporal para verlo claro
        int resultadoDeAbajo = factorialRecursivo(n - 1);

        // Chivato para ver cómo "subimos" y multiplicamos
        int miResultado = n * resultadoDeAbajo;
        System.out.println("   Subiendo: Multiplicamos " + n + " * " + resultadoDeAbajo + " = " + miResultado);

        return miResultado;

        // Reflexionad sobre lo que imprime por pantalla... por dónde empieza en realidad??
    }
}