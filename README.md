Este código está excelente, Jhoan. Refleja muy bien el uso de Encapsulamiento y el manejo de objetos dentro de una lista dinámica. Con esta base, tu README debe ser claro y destacar estas habilidades técnicas.

Aquí tienes el contenido para el README.md de tu proyecto de Carrito de Compras:

📝 Contenido para tu README.md
Markdown
# 🛒 Sistema de Carrito de Compras - Java POO

Este proyecto simula el funcionamiento de un carrito de compras básico, permitiendo la gestión de productos, cantidades y el cálculo automático de totales. Desarrollado como parte de las actividades prácticas del programa **ADSO**.

## 📖 Descripción
El sistema permite instanciar productos de dos maneras (constructor vacío y con parámetros), validando que los precios sean valores positivos y almacenándolos en una lista dinámica para procesar el total de una venta.

## 🛠️ Pilares de POO Implementados
- **Encapsulamiento:** Atributos de clase (`nombre`, `precio`, `cantidad`) definidos como `private`, con acceso mediante métodos públicos.
- **Validación de Lógica:** Uso de lógica condicional en los `setters` para asegurar la integridad de los datos (evitar precios negativos).
- **Abstracción:** Representación de una entidad del mundo real (un Producto) mediante código Java.

## 💻 Características Técnicas
- **ArrayList:** Gestión de una colección de objetos tipo `Producto`.
- **Bucles (For-each):** Recorrido eficiente de la lista para calcular acumulados y mostrar información.
- **Formateo de Salida:** Presentación clara de detalles y subtotales en consola.

## 📦 Estructura de Clases
- `Producto.java`: Define la estructura, constructores y métodos de los artículos.
- `App.java`: Ejecuta la lógica del negocio, crea los objetos y genera el resumen de la compra.

## 🚀 Cómo ejecutar
1. Clona este repositorio o descarga los archivos.
2. Compila el proyecto desde tu terminal:
   ```bash
   mvn compile
Ejecuta la aplicación:

Bash
mvn exec:java -Dexec.mainClass="com.carrito.App"
Desarrollado por: Jhoan Sebastián Agudelo - ADSO 💻


---

### 💡 Un pequeño consejo técnico:

En tu archivo `Producto.java`, tienes una validación en `setPrecio` para que no sea menor a 0. ¡Eso está genial! Como reto adicional, podrías hacer lo mismo con la **cantidad**, asegurándote de que no se puedan vender "0" o cantidades negativas de un producto.

Por ejemplo:
```java
public void setCantidad(int cantidad) {
    if (cantidad > 0) {
        this.cantidad = cantidad;
    } else {
        System.out.println("La cantidad debe ser al menos 1");
    }
}
