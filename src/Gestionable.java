/**
 * Interfaz que define un comportamiento común
 * para los elementos gestionables del inventario.
 *
 * Todas las clases de productos deberán proporcionar
 * una forma de mostrar su información.
 */
public interface Gestionable {

    /**
     * Muestra la información correspondiente al producto.
     */
    void mostrarInformacion();
}