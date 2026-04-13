package recursividad;

public class Cohete {

    public static void main(String[] args) throws InterruptedException {
        int segundos = 5;

        System.out.println("Preparando lanzamiento con BUCLE (Método tradicional):");
        cuentaAtrasBucle(segundos);

        System.out.println("\n--------------------------------------------------\n");

        System.out.println("Preparando lanzamiento con RECURSIVIDAD (El nuevo método):");
        cuentaAtrasRecursiva(segundos);
    }

    // 1. EL ENFOQUE ITERATIVO
    public static void cuentaAtrasBucle(int n) throws InterruptedException {
        for (int i = n; i > 0; i--) {
            System.out.println("T-minus: " + i);
            Thread.sleep(1000); // Pausa de 1 segundo para darle emoción
        }
        System.out.println("¡Despegue!");
    }

    // 2. EL ENFOQUE RECURSIVO
    public static void cuentaAtrasRecursiva(int n) throws InterruptedException {

        // PILAR 1: El Caso Base (La condición de salida)
        if (n == 0) {
            System.out.println("¡Despegue!");
            return; // ¡Esto detiene la cadena de llamadas!!! ¡Imprescindible!
        }

        // Lo que hace la función en este paso
        System.out.println("T-minus: " + n);
        Thread.sleep(1000); // Pausa de 1 segundo

        // PILAR 2 y 3: El Paso Recursivo y la Convergencia
        // La función se llama a sí misma, pero acercándose al cero (n - 1)
        cuentaAtrasRecursiva(n - 1);
    }
}