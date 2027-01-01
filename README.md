# Kata 2 - Ingeniería del Software II

En esta segunda kata he trabajado con la lectura y el procesamiento de datos desde un archivo o fuente externa en Java, organizando el código para separar la lógica de negocio de la carga de datos.

## ¿Qué he hecho en esta kata?

* He estructurado el proyecto en paquetes siguiendo una buena separación de responsabilidades.
* He creado el modelo de datos propio para representar la información con la que trabaja la aplicación sin depender directamente del formato de origen.
* He implementado la lectura y transformación de los datos de entrada a objetos de mi modelo.
* He comprobado desde el `Main` que los datos se cargan y se muestran correctamente por consola.

## Estructura del proyecto

* `model`: clases o *records* que representan el dominio de la aplicación.
* `io` / `ports` y `adapters`: clases encargadas de leer y convertir los datos desde la fuente externa.
* `Main.java`: punto de entrada donde se ejecuta y se prueba todo el flujo.

## Cómo ejecutarlo

1. Clonar o abrir el proyecto en **IntelliJ IDEA**.
2. Esperar a que se sincronicen las dependencias (si usa Maven).
3. Ejecutar la clase `Main.java` y revisar la salida en consola.

## Vídeo 
Enlace al vídeo de la kata 2: https://youtu.be/E7J2NnWbdyA
