package ficheros0.nio;

public class E8 {
    public static void main(String[] args) {
        // Creamos una instancia del record
        VehiculoDTO miCoche = new VehiculoDTO("1234ABC", "Toyota", 2022);

        // Accedemos a los datos (sin usar 'get')
        System.out.println("Matrícula: " + miCoche.matricula());

        // El toString ya viene implementado
        System.out.println("Datos completos: " + miCoche);
    }
}