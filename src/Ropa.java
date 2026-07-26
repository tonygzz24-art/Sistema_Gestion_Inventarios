/**
 * Clase derivada que representa un producto de tipo ropa.
 *
 * Hereda los atributos y métodos comunes de la clase Producto
 * y agrega información específica de las prendas de vestir.
 */
public class Ropa extends Producto {

    // Atributos exclusivos de los productos de tipo ropa
    private String talla;
    private String color;

    /**
     * Constructor de la clase Ropa.
     */
    public Ropa(String codigo, String nombre, double precio,
                int cantidad, String talla, String color) {

        // Llama al constructor de la clase Producto
        super(codigo, nombre, precio, cantidad);

        this.talla = talla;
        this.color = color;
    }

    public String getTalla() {
        return talla;
    }

    public String getColor() {
        return color;
    }

    /**
     * Sobrescribe el método abstracto de Producto
     * para indicar el tipo de producto.
     */
    @Override
    public String obtenerTipo() {
        return "Ropa";
    }

    /**
     * Sobrescribe el método mostrarInformacion()
     * con la información específica de la ropa.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo: " + obtenerTipo());
        System.out.println("Código: " + getCodigo());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Cantidad: " + getCantidad());
        System.out.println("Talla: " + talla);
        System.out.println("Color: " + color);
        System.out.println("Valor en inventario: $" + calcularValorInventario());
    }
}