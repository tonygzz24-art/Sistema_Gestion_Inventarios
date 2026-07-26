/**
 * Clase abstracta que representa un producto dentro
 * del Sistema de Gestión de Inventarios.
 *
 * Contiene los atributos y métodos comunes que serán
 * utilizados por los diferentes tipos de productos.
 */
public abstract class Producto implements Gestionable {

    // Atributos comunes de todos los productos
    private String codigo;
    private String nombre;
    private double precio;
    private int cantidad;

    /**
     * Constructor de la clase Producto.
     */
    public Producto(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Métodos para obtener los datos del producto
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    /**
     * Calcula el valor total del producto en inventario.
     */
    public double calcularValorInventario() {
        return precio * cantidad;
    }

    /**
     * Método abstracto.
     * Cada subclase deberá definir su propio tipo de producto.
     */
    public abstract String obtenerTipo();

    /**
     * Método abstracto para mostrar información específica.
     */
    public abstract void mostrarInformacion();
}