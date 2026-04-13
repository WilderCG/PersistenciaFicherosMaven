package recursividad;

public class HechizoRPG {

    /**
     Estáis programando un juego de rol (RPG).
     Cuando el jugador lanza un "Hechizo de Caos",
     el daño que hace a los enemigos se calcula sumando todos los dígitos de su nivel de poder.
     Si su nivel de poder es 456, el daño será 4 + 5 + 6 = 15.
     Cread una función recursiva que reciba un número entero y devuelva la suma de sus dígitos.

     Pistas:
        Para sacar el último dígito de un número en Java, usad el módulo de 10 (numero % 10).
            Por ejemplo: 456 % 10 da 6.
        Para quitarle el último dígito a un número, divididlo entre 10 (numero / 10).
            Por ejemplo: 456 / 10 da 45.
        ¿El caso base? Cuando el número sea menor de 10 (solo tiene un dígito),
            ¡simplemente devolved ese número!
    **/
    public static void main(String[] args) {
        System.out.println("🧙‍♂️ Calculando el daño del Hechizo de Caos:\n");

        // Prueba 1
        int nivelPoder1 = 456;
        int dano1 = sumarDigitos(nivelPoder1);
        System.out.println("Nivel de poder: " + nivelPoder1);
        System.out.println("¡Daño infligido: " + dano1 + " puntos! (4+5+6)");

        System.out.println("-----------------------------------");

        // Prueba 2 (Un nivel de poder enorme)
        int nivelPoder2 = 9999;
        int dano2 = sumarDigitos(nivelPoder2);
        System.out.println("Nivel de poder: " + nivelPoder2);
        System.out.println("¡Daño infligido: " + dano2 + " puntos! (9+9+9+9)");
    }

    // EL MÉTODO RECURSIVO
    public static int sumarDigitos(int numero) {
        // Caso base: si el número tiene un solo dígito
        if (numero < 10) {
            return numero;
        }

        // Paso recursivo: sacamos el último dígito y se lo sumamos al resto
        int ultimoDigito = numero % 10;
        int restoDelNumero = numero / 10;

        return ultimoDigito + sumarDigitos(restoDelNumero);
    }
}