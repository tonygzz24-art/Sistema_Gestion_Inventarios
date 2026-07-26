/**
 * Clase derivada que representa un producto electrónico.
 *
 * Hereda los atributos y métodos comunes de la clase Producto
 * y agrega información específica de los productos electrónicos.
 */
public class Electronico extends Producto {

    // Atributo exclusivo de los productos electrónicos
    private int garantiaMeses;

    /**
     * Constructor de la clase Electronico.
     */
    public Electronico(String codigo, String nombre, double precio,
                       int cantidad, int garantiaMeses) {

        // Llama al constructor de la clase Producto
        super(codigo, nombre, precio, cantidad);

        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    /**
     * Sobrescribe el método abstracto de Producto
     * para indicar el tipo de producto.
     */
    @Override
    public String obtenerTipo() {
        return "Electrónico";
    }

    /**
     * Sobrescribe el método mostrarInformacion()
     * con la información específica del producto electrónico.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo: " + obtenerTipo());
        System.out.println("Código: " + getCodigo());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Cantidad: " + getCantidad());
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Valor en inventario: $" + calcularValorInventario());
    }
}