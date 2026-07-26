/**
 * Clase principal del Sistema de Gestión de Inventarios.
 *
 * En esta clase se crean diferentes tipos de productos
 * y se demuestra el uso del polimorfismo.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("     SISTEMA DE GESTION DE INVENTARIOS");
        System.out.println("========================================");

        /*
         * Creación de diferentes productos.
         *
         * Aunque cada objeto pertenece a una subclase diferente,
         * todos pueden ser almacenados como objetos de tipo Producto.
         * Esto permite aplicar polimorfismo.
         */
        Producto producto1 = new Electronico(
                "E001",
                "Laptop",
                18500.00,
                3,
                24
        );

        Producto producto2 = new Alimento(
                "A001",
                "Leche",
                32.50,
                20,
                "15/08/2026"
        );

        Producto producto3 = new Ropa(
                "R001",
                "Playera",
                350.00,
                10,
                "L",
                "Negro"
        );

        /*
         * Los diferentes productos se almacenan
         * dentro de un mismo arreglo de tipo Producto.
         */
        Producto[] inventario = {
                producto1,
                producto2,
                producto3
        };

        System.out.println("\nPRODUCTOS REGISTRADOS EN EL INVENTARIO");
        System.out.println("========================================");

        double valorTotalInventario = 0;

        /*
         * Demostración de polimorfismo.
         *
         * Se utiliza el mismo método mostrarInformacion()
         * para todos los productos. Java ejecuta automáticamente
         * la versión correspondiente a cada subclase.
         */
        for (Producto producto : inventario) {

            System.out.println();

            producto.mostrarInformacion();

            valorTotalInventario += producto.calcularValorInventario();

            System.out.println("----------------------------------------");
        }

        /*
         * Muestra el valor económico total
         * de todos los productos registrados.
         */
        System.out.println("\nRESUMEN DEL INVENTARIO");
        System.out.println("========================================");
        System.out.println("Cantidad de tipos de productos: "
                + inventario.length);

        System.out.println("Valor total del inventario: $"
                + valorTotalInventario);

        System.out.println("\nPrograma ejecutado correctamente.");
    }
}