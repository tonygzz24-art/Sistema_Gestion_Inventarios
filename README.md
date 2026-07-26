# Sistema de Gestión de Inventarios

Proyecto desarrollado en Java como parte de la Actividad Formativa 4 de Programación Orientada a Objetos.

## Descripción

El proyecto consiste en un sistema sencillo para representar y gestionar diferentes tipos de productos dentro de un inventario.

Se desarrolló una clase abstracta llamada `Producto`, de la cual se derivan diferentes tipos de productos:

- `Electronico`
- `Alimento`
- `Ropa`

Cada producto contiene información general como código, nombre, precio y cantidad. Además, cada subclase incorpora características propias dependiendo del tipo de producto.

## Estructura del proyecto

- `Producto.java`: clase abstracta que contiene los atributos y métodos comunes.
- `Electronico.java`: representa productos electrónicos y agrega el tiempo de garantía.
- `Alimento.java`: representa alimentos y agrega la fecha de caducidad.
- `Ropa.java`: representa prendas de vestir y agrega talla y color.
- `Gestionable.java`: interfaz que establece el comportamiento para mostrar información.
- `Main.java`: clase principal donde se crean los objetos y se ejecuta el programa.

## Conceptos de Programación Orientada a Objetos utilizados

Durante el desarrollo del proyecto se aplicaron diferentes conceptos de POO:

- **Abstracción:** mediante la clase abstracta `Producto`.
- **Herencia:** las clases `Electronico`, `Alimento` y `Ropa` heredan de `Producto`.
- **Polimorfismo:** los diferentes productos se almacenan como objetos de tipo `Producto` y utilizan su propia implementación de los métodos.
- **Encapsulamiento:** los atributos se mantienen privados y se consultan mediante métodos.
- **Interfaces:** se utiliza `Gestionable` para definir un comportamiento común.

## Funcionamiento

El programa crea diferentes productos y los almacena dentro de un inventario. Posteriormente muestra la información de cada producto y calcula su valor dentro del inventario utilizando el precio y la cantidad disponible.

Finalmente, muestra un resumen con la cantidad de tipos de productos registrados y el valor económico total del inventario.

## Herramientas utilizadas

- Java
- IntelliJ IDEA
- Git
- GitHub

## Autor

Antonio González