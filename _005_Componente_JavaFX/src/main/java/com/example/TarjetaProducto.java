package com.example;

import java.io.InputStream;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class TarjetaProducto extends VBox {

	// Propiedades del producto
	private String nombre;
	private double precio;

	// Controles del componente
	private ImageView imgProducto;
	private Label lblNombre;
	private Label lblPrecio;
	private Separator separador;
	private Button btnVer;

	// Constructor por defecto (delega en el constructor con parámetros)
	public TarjetaProducto() {
		this("Nombre", 0.0);
	}

	// Constructor con parámetros
	public TarjetaProducto(String nombre, double precio) {
		super();
		this.nombre = nombre;
		this.precio = precio;

		this.crearInterfaz();
		this.actualizarDatos();
	}

	private void crearInterfaz() {
		// Configuración y estilo del contenedor (tarjeta)
		this.setSpacing(10);
		this.setPadding(new Insets(15));
		this.setAlignment(Pos.CENTER);
		this.setStyle("-fx-background-color: white; " + "-fx-border-color: #dedede; " + "-fx-border-radius: 10px; "
				+ "-fx-background-radius: 10px; " + "-fx-padding: 15px; "
				+ "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");

		// Configuración de la imagen
		this.imgProducto = new ImageView();
		this.imgProducto.setFitWidth(150);
		this.imgProducto.setFitHeight(100);
		this.imgProducto.setPreserveRatio(true);

		// Configuración de los textos
		this.lblNombre = new Label();
		this.lblNombre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

		this.lblPrecio = new Label();
		this.lblPrecio.setStyle("-fx-font-size: 16px; -fx-text-fill: #2e7d32; -fx-font-weight: bold;");

		// Separador
		this.separador = new Separator();

		// Configuración del botón y estilos
		this.btnVer = new Button("Ver producto");
		this.btnVer.setMaxWidth(Double.MAX_VALUE);
		this.btnVer.setStyle(
				"-fx-background-color: #1976d2; " + 
				"-fx-text-fill: white; " + 
				"-fx-font-weight: bold; " + 
				"-fx-background-radius: 5px;"
				);

		// Mejora adicional: cambiar estilo del botón al pasar el ratón por encima
		this.btnVer.setOnMouseEntered(_ -> {
			this.btnVer.setStyle(
					"-fx-background-color: #2196F3; " + 
					"-fx-text-fill: white; " + 
					"-fx-font-weight: bold; " + 
					"-fx-background-radius: 5px; " + 
					"-fx-cursor: hand;"
					);
		});

		this.btnVer.setOnMouseExited(_ -> {
			this.btnVer.setStyle("-fx-background-color: #1976d2; " + "-fx-text-fill: white; "
					+ "-fx-font-weight: bold; " + "-fx-background-radius: 5px;");
		});

		// Evento de clic del botón
		this.btnVer.setOnAction(_ -> {
			this.mostrarDetalle();
		});

		// Añadir todos los controles al VBox en orden
		this.getChildren().addAll(this.imgProducto, this.lblNombre, this.lblPrecio, this.separador, this.btnVer);
		fondoES();
	}

	private void fondoES() {
		this.setOnMouseEntered(_ -> {
			this.setStyle(
					"-fx-background-color: red; " + 
					"-fx-text-fill: white; " + 
					"-fx-font-weight: bold; " + 
					"-fx-background-radius: 5px;");
		});
		this.setOnMouseExited(_ -> {
			this.setStyle(            
					"-fx-background-color: green; " +
		            "-fx-text-fill: white; " +
		            "-fx-font-weight: bold; " +
		            "-fx-background-radius: 5px;");
		});
	}

	private void actualizarDatos() {
		this.lblNombre.setText(this.nombre);
		this.lblPrecio.setText(String.format("%.2f €", this.precio));
	}

	public void setImagen(String ruta) {
		try {
			// Asegura que la ruta comience con "/" para buscar desde src/main/resources
			String rutaNormalizada = ruta.startsWith("/") ? ruta : "/" + ruta;
			InputStream flujoImagen = getClass().getResourceAsStream(rutaNormalizada);

			if (flujoImagen != null) {
				Image imagen = new Image(flujoImagen);
				this.imgProducto.setImage(imagen);
			} else {
				System.out.println("No se encontró el archivo de imagen en: " + ruta);
			}
		} catch (Exception e) {
			System.out.println("No se pudo cargar la imagen: " + ruta);
		}
	}

	private void mostrarDetalle() {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Detalle del producto");
		alert.setHeaderText(null);

		String mensaje = String.format("Nombre: %s\nPrecio: %.2f €", this.nombre, this.precio);

		alert.setContentText(mensaje);
		alert.showAndWait();
	}
}