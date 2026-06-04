# Sistema de Gestión de Telefonía Móvil en Java

Este proyecto consiste en una aplicación backend desarrollada en Java para la **administración y facturación de cuentas de telefonía móvil**. El sistema implementa las reglas de negocio necesarias para gestionar clientes, equipos celulares y contratos de telefonía bajo las modalidades de planes prepago y postpago, garantizando la persistencia de la información mediante un módulo de manejo de archivos.

El software destaca por un diseño de arquitectura modular que aplica de forma estricta los pilares de la Programación Orientada a Objetos (POO), especialmente la herencia y el polimorfismo.

## 🛠️ Conceptos de Java y Arquitectura Aplicados

- **Herencia y Polimorfismo:** Modelado de abstracciones de cuentas telefónicas a través de una jerarquía de clases (`CuentaPrepago` y `CuentaPostpago`) que extienden una base común, permitiendo aplicar tarifas y lógicas de consumo diferenciadas dinámicamente.
- **Estructuración por Paquetes (Packages):** Organización limpia del código fuente dividiendo las responsabilidades en capas lógicas independientes (`com.java.clases`, `archivos`, `util`).
- **Persistencia de Datos:** Implementación de un módulo dedicado (`ManejoArchivos`) encargado del almacenamiento, serialización o parseo de datos para conservar el estado de las cuentas entre ejecuciones del programa.
- **Encapsulamiento de Negocio:** Encapsulación de entidades comerciales complejas interrelacionadas (`Cliente`, `Equipo`, `Plan`) resguardando la integridad de los datos mediante modificadores de acceso.

🚀 Compilación y Ejecución
Al tratarse de una aplicación Java estándar (Java SE), puede ejecutarse desde la terminal o importando la estructura en cualquier IDE moderno (Eclipse, IntelliJ IDEA, NetBeans).

Requisitos
Java JDK 11 o superior instalado localmente.

Pasos para Compilar (Consola)
Abra la consola en el directorio raíz del proyecto y compile el árbol completo de paquetes ejecutando:
mkdir -p bin
javac -d bin src/com/java/clases/*.java src/archivos/*.java src/util/*.java
Pasos para Ejecutar
Una vez compilado, puedes lanzar la aplicación ejecutando la clase principal encargada del flujo de ejecución (asegúrate de apuntar a la clase que contiene el método mainfinal):
java -cp bin com.java.clases.Main
