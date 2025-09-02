# TiendaOnlineSystem_S3

## Descripción General
TiendaOnlineSystem_S3 es un sistema de tienda online desarrollado en Java, que implementa patrones de diseño como Command y Decorator para la gestión de productos, carrito de compras, descuentos y pedidos. El sistema está estructurado en módulos claros y desacoplados, facilitando la extensión y el mantenimiento.

## Estructura del Proyecto

```
src/
	command/      # Comandos para operaciones sobre el carrito y descuentos (patrón Command)
	controller/   # Controladores de lógica de negocio y conexión con vistas
	core/         # Lógica central, como el gestor de descuentos (patrón Singleton)
	demo/         # Aplicaciones de consola y demo de uso
	discount/     # Decoradores y componentes para aplicar descuentos (patrón Decorator)
	model/        # Entidades del dominio: Producto, Carrito, Usuario, etc.
	service/      # Servicios para lógica de negocio: Carrito, Catálogo, Pedido
	view/         # Vistas para mostrar información al usuario en consola
```

## Descripción de Carpetas Principales

- **command/**: Implementa el patrón Command para encapsular acciones como agregar, eliminar productos y aplicar descuentos.
- **controller/**: Controladores que gestionan la lógica de negocio y la interacción entre servicios y vistas.
- **core/**: Contiene el gestor de descuentos central (DiscountManager).
- **demo/**: Ejemplo de uso y aplicación principal de consola.
- **discount/**: Implementa el patrón Decorator para la lógica de descuentos.
- **model/**: Define las entidades principales del dominio de la tienda.
- **service/**: Servicios que encapsulan la lógica de negocio reutilizable.
- **view/**: Vistas para la presentación en consola.

## Ejecución
Para ejecutar la aplicación de consola, compila el proyecto y ejecuta la clase `demo.TiendaOnlineDemo`.

## Autores
* Karla Santibáñez Gutiérrez

---
