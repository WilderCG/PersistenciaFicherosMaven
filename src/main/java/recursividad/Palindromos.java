package recursividad;

import java.util.Scanner;

public class Palindromos {

    /**
     * La puerta secreta (Palíndromos)
     * Estáis programando un juego de espías.
     * Para abrir la puerta de la base secreta, el jugador debe introducir una contraseña que sea un palíndromo
     * (una palabra que se lee igual del derecho que del revés, como "oso", "radar" o "reconocer").
     * Cread un método recursivo que devuelva true si la palabra es un palíndromo y false si no lo es.
     * <p>
     * Pistas:
     * ¿Cuál es el caso base? Una palabra de 0 o 1 letra siempre es un palíndromo.
     * ¿Cuál es el paso recursivo? Comprueba si la primera y la última letra son iguales.
     * Si lo son, quítalas y vuelve a llamar a la función con las letras del medio.
     * (En Java podéis usar palabra.charAt() y palabra.substring()).
     **/

    public static void main(String[] args) {
        // Preparamos el Scanner para leer el teclado
        Scanner sc = new Scanner(System.in);

        System.out.println("🕵️‍♂️ ¡Bienvenido a la entrada de la Base Secreta!");
        System.out.print("Introduce la contraseña para intentar abrir la puerta: ");

        // Guardamos lo que el usuario escribe
        String entradaUsuario = sc.nextLine();

        // TRUCO PRO: Limpiamos la palabra antes de analizarla.
        // Lo pasamos todo a minúsculas y quitamos los espacios en blanco.
        // Así "Radar" o "Amo la paloma" funcionarán perfectamente.
        String palabraLimpia = entradaUsuario.toLowerCase().replace(" ", "");

        // Llamamos a nuestra función recursiva con la palabra ya limpia
        boolean abierta = esPalindromo(palabraLimpia);

        System.out.println("\nAnalizando el patrón de seguridad...");

        // Comprobamos el resultado
        if (abierta) {
            System.out.println("¡ACCESO CONCEDIDO! '" + entradaUsuario + "' es un palíndromo. Pasa rápido.");
        } else {
            System.out.println("¡ACCESO DENEGADO! '" + entradaUsuario + "' NO es palíndromo. ¡ALARMAS ACTIVADAS!");
        }

        // Cerramos el teclado por buena práctica
        sc.close();
    }

    public static boolean esPalindromo(String palabra) {
        // 1. EL CASO BASE:
        // Si hemos ido recortando la palabra y nos queda 1 letra (o ninguna),
        // significa que todas las letras anteriores coincidían. ¡Es un palíndromo!
        if (palabra.length() <= 1) {
            return true;
        }

        // 2. COMPROBACIÓN DEL EXTREMO:
        // Miramos la primera y la última letra
        char primeraLetra = palabra.charAt(0);
        char ultimaLetra = palabra.charAt(palabra.length() - 1);

        // Si son diferentes, se rompe la regla. No es un palíndromo.
        if (primeraLetra != ultimaLetra) {
            return false;
        }

        // 3. EL PASO RECURSIVO:
        // Si las letras extremas son iguales, las "cortamos".
        // Extraemos lo que hay en el medio y se lo pasamos a una nueva llamada recursiva.
        String letrasDelMedio = palabra.substring(1, palabra.length() - 1);

        return esPalindromo(letrasDelMedio);
    }
}