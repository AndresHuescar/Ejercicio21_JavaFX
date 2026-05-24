package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Etiqueta principal de la ventana
        Label titulo = new Label("Diálogo de entrada de texto");

        // Botón que abrirá el diálogo
        Button botonAbrirDialogo = new Button("Introducir texto");

        // Evento que se ejecuta al pulsar el botón
        botonAbrirDialogo.setOnAction(event -> {

            // Creo un diálogo de entrada de texto
            TextInputDialog dialogo = new TextInputDialog();

            // Configuro el título del diálogo
            dialogo.setTitle("Entrada de texto");

            // Configuro el encabezado del diálogo
            dialogo.setHeaderText("Introduce un texto");

            // Configuro el mensaje que verá el usuario
            dialogo.setContentText("Texto:");

            // Muestro el diálogo y guardo el resultado
            Optional<String> resultado = dialogo.showAndWait();

            // Si el usuario ha escrito algo y pulsa aceptar, se muestra en consola
            resultado.ifPresent(texto -> {
                System.out.println("Texto introducido: " + texto);
            });
        });

        // VBox organiza los elementos en vertical
        VBox root = new VBox(15);
        root.getChildren().addAll(titulo, botonAbrirDialogo);

        // Estilo para centrar los elementos y añadir margen interior
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Creo la escena principal
        Scene scene = new Scene(root, 450, 250);

        // Configuro y muestro la ventana principal
        stage.setTitle("Ejercicio 21 - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}