package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Controller extends Application {

    // Estados guardado/carga
    EstadoTarjeta et1g;
    EstadoTarjeta et2g;
    EstadoTarjeta et3g;
    
    EstadoTarjeta et1c;
    EstadoTarjeta et2c;
    EstadoTarjeta et3c;
	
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
        
        BotonesEstado btnState = new BotonesEstado();

        // Guardar Estado
        btnState.setOnGuardar(() -> {
        	System.out.println("Botón guardar pulsado...");
        	et1g = new EstadoTarjeta(t1.getNombre(), t1.getPrecio(), t1.getProductQuantity(), true, t1.getRuta());
        	et1g.guardarEstado("./tarjeta1.ser");
            et2g = new EstadoTarjeta(t2.getNombre(), t2.getPrecio(), t2.getProductQuantity(), true, t2.getRuta());
            et2g.guardarEstado("./tarjeta2.ser");
            et3g = new EstadoTarjeta(t3.getNombre(), t3.getPrecio(), t3.getProductQuantity(), true, t3.getRuta());
            et3g.guardarEstado("./tarjeta3.ser");
        });
        btnState.setOnCargar(() -> {
        	System.out.println("Botón cargar pulsado...");
        	et1c = et1g.cargarEstado("./tarjeta1.ser");
        	et2c = et2g.cargarEstado("./tarjeta2.ser");
        	et3c = et3g.cargarEstado("./tarjeta3.ser");
        	
        	if (et1c != null) {
        		t1.setAndUpdate(et1c.getNombre(), et1c.getPrecio(), et1c.getCantidad(), et1c.getRutaImagen());
        	}
        	if (et2c != null) {
        		t2.setAndUpdate(et2c.getNombre(), et2c.getPrecio(), et2c.getCantidad(), et2c.getRutaImagen());
        	}
        	if (et3c != null) {
        		t3.setAndUpdate(et3c.getNombre(), et3c.getPrecio(), et3c.getCantidad(), et3c.getRutaImagen());
        	}

        	
        });
        
        // Añadir las tarjetas al contenedor
        contenedor.getChildren().addAll(t1, t2, t3);
        anchorContainer.getChildren().addAll(c1, contenedor, btnState);
        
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