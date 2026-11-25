package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Controller extends Application {

    @Override
    public void start(Stage stage) {
        // Contenedor para las tarjetas
        HBox contenedor = new HBox(20);
        contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);

        // Crear varias tarjetas de productos
        TarjetaProducto t1 = new TarjetaProducto("Portátil Pro", 799.00);
        t1.setImagen("/portatil.jpg");

        TarjetaProducto t2 = new TarjetaProducto("Monitor 27\"", 289.00);
        t2.setImagen("/monitor.jpg");

        TarjetaProducto t3 = new TarjetaProducto("Teclado Mecánico", 99.00);
        t3.setImagen("/teclado.jpg");

        // Añadir las tarjetas al contenedor
        contenedor.getChildren().addAll(t1, t2, t3);

        // Escena y ventana
        Scene escena = new Scene(contenedor);
        stage.setTitle("Catálogo de productos");
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}