package com.example;

import java.io.InputStream;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class CarritoCompra extends HBox {

	private int numProductos;
	private double importeTotal;

	private ImageView ivCarrito;
	private Label lblNumProd;
	private Label lblProdAdded;
	private Label lblImpTotal;
	private Separator separador;

	public CarritoCompra(String rutaImagen) {
		this.numProductos = 0;
		this.importeTotal = 0;

		this.ivCarrito = new ImageView();
		this.lblNumProd = new Label();
		this.lblImpTotal = new Label();
		this.lblProdAdded = new Label();
		this.separador = new Separator();
		this.separador.setOrientation(javafx.geometry.Orientation.VERTICAL);
		
		thisStyle();
		
		mostrarImagen(rutaImagen);
		
		lblStyle();
		
		this.getChildren().addAll(ivCarrito, lblNumProd, separador, lblProdAdded, lblImpTotal);
	}
	
	private void thisStyle() {
		this.setSpacing(30);
		this.setAlignment(Pos.CENTER);
		this.setStyle("-fx-background-color: #E6F4DAFF; " + "-fx-background-radius: 10px; " + "-fx-padding: 10px; "
				+ "-fx-border-color: #B7CBB0FF; " + "-fx-border-radius: 10px;");
	}
	
	private void lblStyle() {
		
		String style = "-fx-font-weight: bold;";
		
		lblImpTotal.setStyle(style);
		lblNumProd.setStyle(style);
		lblProdAdded.setStyle(style);
		
		this.lblNumProd.setText(String.format("Carrito: %d producto(s)", numProductos));
		this.lblProdAdded.setText(String.format("Último producto añadido:\n%s", "-"));
		this.lblImpTotal.setText(String.format("Importe total:\n%.2f €", importeTotal));
	}
	
	private void mostrarImagen(String rutaImagen) {
		this.ivCarrito.setFitWidth(50);
		this.ivCarrito.setFitHeight(30);
		this.ivCarrito.setPreserveRatio(true);
		
		try {
			String rutaNormalizada = rutaImagen.startsWith("/") ? rutaImagen : "/" + rutaImagen;
			InputStream flujoImagen = getClass().getResourceAsStream(rutaNormalizada);

			if (flujoImagen != null) {
				Image imagen = new Image(flujoImagen);
				this.ivCarrito.setImage(imagen);
			} else {
				System.out.println("No se encontró el archivo de imagen en: " + rutaImagen);
			}

		} catch (Exception e) {
			System.out.println("No se pudo cargar la imagen: " + rutaImagen);
		}
	}

	public void agregarProducto(String nombre, double precioUnitario, int cantidad) {
		this.numProductos += cantidad;
		this.importeTotal += precioUnitario * cantidad;

		this.lblNumProd.setText(String.format("Carrito: %d producto(s)", this.numProductos));
		this.lblProdAdded.setText(String.format("Último producto añadido:\n%s", nombre));
		this.lblImpTotal.setText(String.format("Importe total:\n%.2f €", this.importeTotal));
	}
}
