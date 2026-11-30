package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Controller extends Application {

    @Override
    public void start(Stage stage) {
        // Contenedor para las tarjetas
    	VBox anchorContainer = new VBox(20);
    	anchorContainer.setPadding(new Insets(20));
    	CarritoCompra c1 = new CarritoCompra("/carrito.png");
    	
        HBox contenedor = new HBox(20);
        //contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);

        // Crear varias tarjetas de productos
        TarjetaProducto t1 = new TarjetaProducto("Portátil Pro", 799.00);
        t1.setImagen("/portatil.jpg");
        
        TarjetaProducto t2 = new TarjetaProducto("Monitor 27\"", 289.00);
        t2.setImagen("/monitor.jpg");

        TarjetaProducto t3 = new TarjetaProducto("Teclado Mecánico", 99.00);
        t3.setImagen("/teclado.jpg");

        // Conectar las tarjetas con el carrito mediante la interfaz funcional
        ProductoCarritoListener listener = c1::agregarProducto;
        t1.setOnProductoAdded(listener);
        t2.setOnProductoAdded(listener);
        t3.setOnProductoAdded(listener);
        
        // Añadir las tarjetas al contenedor
        contenedor.getChildren().addAll(t1, t2, t3);
        anchorContainer.getChildren().addAll(c1, contenedor);
        
        // Escena y ventana
        Scene escena = new Scene(anchorContainer);
        stage.setTitle("Catálogo de productos");
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}