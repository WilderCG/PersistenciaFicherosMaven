package ficheros0.nio;


public record VehiculoDTO(String matricula, String marca, int anioFabricacion) {
    // ¡Listo! No necesitas escribir constructores, getters, ni toString.
    // Pero podría sobrescribirlo si quisiera... lo veremos para crear los json...
}
