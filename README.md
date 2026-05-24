# Ejercicio 21 - JavaFX

## Descripción

Este proyecto corresponde al ejercicio 21 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear una aplicación que abra un diálogo de entrada de texto al pulsar un botón y muestre el texto introducido en la consola.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- IntelliJ IDEA

## Funcionamiento

La aplicación muestra una ventana principal con un botón llamado **Introducir texto**.

Cuando el usuario pulsa el botón, se abre un diálogo donde puede escribir un texto.

Al aceptar el diálogo, el texto introducido se muestra en la consola de IntelliJ.

## Ejemplo de salida en consola

```text
Texto introducido: Hola JavaFX
```

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: ventana principal de la aplicación.
- `Scene`: contenido visual de la ventana.
- `Label`: control utilizado para mostrar texto.
- `Button`: botón que ejecuta una acción.
- `TextInputDialog`: diálogo que permite introducir texto.
- `showAndWait`: muestra el diálogo y espera a que el usuario lo cierre.
- `Optional`: permite comprobar si el usuario ha introducido un valor.
- `setOnAction`: método utilizado para ejecutar código al pulsar un botón.
- `System.out.println`: instrucción utilizada para mostrar el texto en consola.
- `VBox`: layout que organiza los elementos en vertical.

## Estructura del proyecto

```text
Ejercicio21_JavaFX
 ├── pom.xml
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
