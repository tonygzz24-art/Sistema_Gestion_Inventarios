/**
 * Clase derivada que representa un producto alimenticio.
 *
 * Hereda los atributos y métodos comunes de la clase Producto
 * y agrega información específica de los alimentos.
 */
public class Alimento extends Producto {

    // Atributo exclusivo de los productos alimenticios
    private String fechaCaducidad;

    /**
     * Constructor de la clase Alimento.
     */
    public Alimento(String codigo, String nombre, double precio,
                    int cantidad, String fechaCaducidad) {

        // Llama al constructor de la clase Producto
        super(codigo, nombre, precio, cantidad);

        this.fechaCaducidad = fechaCaducidad;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * Sobrescribe el método abstracto de Producto
     * para indicar el tipo de producto.
     */
    @Override
    public String obtenerTipo() {
        return "Alimento";
    }

    /**
     * Sobrescribe el método mostrarInformacion()
     * con la información específica del alimento.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo: " + obtenerTipo());
        System.out.println("Código: " + getCodigo());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Cantidad: " + getCantidad());
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Valor en inventario: $" + calcularValorInventario());
    }
}
