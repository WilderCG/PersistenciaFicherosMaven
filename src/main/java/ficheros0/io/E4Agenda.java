package ficheros0.io;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 1. Clase Serializable
class Contacto implements Serializable {

    // Esta línea es como un "documento de identidad" para una clase en Java,
    // y su función principal es asegurar que, al guardar un objeto (Serialización)
    // y volverlo a leer (Deserialización), la versión de la clase sea la misma.
    private static final long serialVersionUID = 1L;

    String nombre, telefono, email;

    public Contacto(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    @Override
    public String toString() {
        return nombre + " | " + telefono + " | " + email;
    }
}

// 2. Clase Principal
public class E4Agenda {

    private static final String ARCHIVO = "archivos/io/mis_contactos.dat";
    private static List<Contacto> agenda = new ArrayList<>();

    public static void main(String[] args) {
        cargarAgenda();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- AGENDA ---");
            System.out.println("1. Ver contactos");
            System.out.println("2. Añadir contacto");
            System.out.println("3. Guardar y Salir");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer,
            // Tenemos que hacerlo después de leer un int, pues el nextInt solo lee el número
            // no el salto de línea, esto es lo que nos pasaba en clase y nos hacía cosas raras...

            if (opcion == 1) {
                agenda.forEach(System.out::println);
            } else if (opcion == 2) {
                System.out.print("Nombre: ");
                String n = sc.nextLine();
                System.out.print("Teléfono: ");
                String t = sc.nextLine();
                System.out.print("Email: ");
                String e = sc.nextLine();
                agenda.add(new Contacto(n, t, e));
            }
        } while (opcion != 3);

        guardarAgenda();
        sc.close();
    }

    // Esta anotación nos la pone el mismo IDE por esta línea:
    // agenda = (List<Contacto>) ois.readObject();
    // estoy haciendo un cast del objeto que leo, le digo que es una lista de Contactos
    // Con esto simplemente le digo que no hace falta que me avise de que puede que los objetos
    // obtenidos son Contactos... don't worry, el mismo IDE me avisa y lo pone haciendo click click...
    @SuppressWarnings("unchecked")
    private static void cargarAgenda() {
        File f = new File(ARCHIVO);
        if (f.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                agenda = (List<Contacto>) ois.readObject();
                System.out.println("Agenda cargada (" + agenda.size() + " contactos).");
            } catch (Exception e) { System.out.println("Error al cargar."); }
        }
    }
    /**
     * Imagina que un objeto en la memoria de Java es como un mueble montado.
     * Para guardarlo, lo desmontas y lo metes en una caja de bytes, usando ObjectOutputStream (serialización)
     * ObjectInputStream (deserialización) es quien abre esa caja y vuelve a montar el mueble siguiendo las instrucciones.
     */
    private static void guardarAgenda() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(agenda);
            System.out.println("Agenda guardada.");
        } catch (Exception e) { System.out.println("Error al guardar."); }
    }
}

