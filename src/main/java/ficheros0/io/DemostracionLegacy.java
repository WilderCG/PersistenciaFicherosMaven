package ficheros0.io;

import java.io.*;

// 1. La clase debe tener la "etiqueta" Serializable
// ¿Por qué le quitamos public??
class UsuarioLegacy implements Serializable {

    // 2. Huella digital de la versión de la clase. Si mañana añades un campo "direccion",
    // deberías cambiar este número a 2L para que Java sepa que la estructura ha evolucionado y no choque con archivos viejos.
    private static final long serialVersionUID = 1L;

    private String username;

    // 3. transient evita que la contraseña se guarde en el archivo binario
    private transient String password;

    public UsuarioLegacy(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    // Sobrescribimos el método toString(). Si no hacemos esto, al intentar imprimir el objeto en pantalla
    //  saldría la dirección de memoria, algo como "UsuarioLegacy@7a81197d". Pruébalo!!
    @Override
    public String toString() {
        return "UsuarioLegacy { username='" + username + "' password='" + password + "'}";
    }
}

public class DemostracionLegacy {
    public static void main(String[] args) {
        UsuarioLegacy usuario = new UsuarioLegacy("admin", "1234");
        File archivo = new File("usuario.dat");

        // SERIALIZACIÓN (Escritura binaria)
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            // Estructura 'try-with-resources'. Al declarar las clases de lectura dentro de los paréntesis del try(),
            // Java se encarga de cerrar el archivo automáticamente al terminar, incluso si hay un error.
            // FileOutputStream: Abre el "tubo" de escritura hacia el disco duro (si no existe, lo crea; si existe, lo sobrescribe).
            // ObjectOutputStream: Convierte nuestros objetos de Java en un flujo de bytes (ceros y unos).
            oos.writeObject(usuario);
            System.out.println("Objeto guardado en binario.");
        } catch (IOException e) { e.printStackTrace(); }

        // DESERIALIZACIÓN (Lectura binaria)
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            // FileInputStream: Abre el "tubo" de comunicación con el archivo.
            // ObjectInputStream: Traduce los bytes puros que llegan por el tubo a objetos de Java.
            UsuarioLegacy recuperado = (UsuarioLegacy) ois.readObject();

            // La contraseña imprimirá 'null' gracias a la palabra clave 'transient'
            System.out.println("Usuario recuperado: " + recuperado.toString());
        } catch (Exception e) { e.printStackTrace(); }
    }
}

