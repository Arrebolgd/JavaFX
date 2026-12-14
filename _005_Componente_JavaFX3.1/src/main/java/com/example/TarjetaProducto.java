package com.example;

import java.io.InputStream;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class TarjetaProducto extends VBox {

	// Constantes
	private final double WIDTH = 200;

	// Propiedades del producto
	private String nombre;
	private String ruta;
	private double precio;

	// Controles del componente
	private ImageView imgProducto;
	private Label lblNombre;
	private Label lblPrecio;
	private Separator separador;
	private Button btnVer;
	private SelectorCantidad sc;

	// Interfaz Funcional
	private ProductoCarritoListener onProductoAdded;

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
		this.setPrefWidth(WIDTH);
		this.setMinWidth(WIDTH);
		this.setMaxWidth(WIDTH);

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

		this.sc = new SelectorCantidad();

		this.lblPrecio = new Label();
		this.lblPrecio.setStyle("-fx-font-size: 16px; -fx-text-fill: #2e7d32; -fx-font-weight: bold;");

		// Separador
		this.separador = new Separator();

		// Configuración del botón y estilos
		this.btnVer = new Button("Añadir al carrito");
		this.btnVer.setMaxWidth(Double.MAX_VALUE);
		this.btnVer.setStyle("-fx-background-color: #1976d2; " + "-fx-text-fill: white; " + "-fx-font-weight: bold; "
				+ "-fx-background-radius: 5px;");

		// Mejora adicional: cambiar estilo del botón al pasar el ratón por encima
		this.btnVer.setOnMouseEntered(_ -> {
			this.btnVer.setStyle("-fx-background-color: #2196F3; " + "-fx-text-fill: white; "
					+ "-fx-font-weight: bold; " + "-fx-background-radius: 5px; " + "-fx-cursor: hand;");
		});

		this.btnVer.setOnMouseExited(_ -> {
			this.btnVer.setStyle("-fx-background-color: #1976d2; " + "-fx-text-fill: white; "
					+ "-fx-font-weight: bold; " + "-fx-background-radius: 5px;");
		});

		// Evento de clic del botón
		this.btnVer.setOnAction(_ -> {
			if (this.onProductoAdded != null) {
				this.onProductoAdded.onProductoAgregado(this.nombre, this.precio, this.sc.getCantidad());
			}
		});

		// Añadir todos los controles al VBox en orden
		this.getChildren().addAll(this.imgProducto, this.lblNombre, this.sc, this.lblPrecio, this.separador,
				this.btnVer);
		fondoES();
	}

	public double getWIDTH() {
		return WIDTH;
	}

	public String getNombre() {
		return nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public String getRuta() {
		return ruta;
	}
	
	public ImageView getImgProducto() {
		return imgProducto;
	}

	public Label getLblNombre() {
		return lblNombre;
	}

	public Label getLblPrecio() {
		return lblPrecio;
	}

	public Separator getSeparador() {
		return separador;
	}

	public Button getBtnVer() {
		return btnVer;
	}

	public SelectorCantidad getSc() {
		return sc;
	}

	public ProductoCarritoListener getOnProductoAdded() {
		return onProductoAdded;
	}

	public void setOnProductoAdded(ProductoCarritoListener onProductoAdded) {
		this.onProductoAdded = onProductoAdded;
	}

	private void fondoES() {
		this.setOnMouseEntered(_ -> {
			this.setStyle("-fx-background-color: #d7e3fc; " + "-fx-border-color: #dedede; "
					+ "-fx-border-radius: 10px; " + "-fx-background-radius: 10px; " + "-fx-padding: 15px; "
					+ "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");
		});
		this.setOnMouseExited(_ -> {
			this.setStyle("-fx-background-color: white; " + "-fx-border-color: #dedede; " + "-fx-border-radius: 10px; "
					+ "-fx-background-radius: 10px; " + "-fx-padding: 15px; "
					+ "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");
		});
	}

	private void actualizarDatos() {
		this.lblNombre.setText(this.nombre);
		this.lblPrecio.setText(String.format("%.2f €", this.precio));
	}

	public void setAndUpdate(String nombre, double precio, int sc, String ruta) {
		this.nombre = nombre;
		this.precio = precio;
		this.ruta = ruta;
		
		this.lblNombre.setText(nombre);
		this.lblPrecio.setText(String.format("%.2f €", this.precio));
		this.sc.setCantidad(sc);
		setImagen(ruta);
	}
	
	public void setSc(SelectorCantidad sc) {
		this.sc = sc;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public void setImgProducto(ImageView imgProducto) {
		this.imgProducto = imgProducto;
	}

	public void setImagen(String ruta) {
		this.ruta = ruta;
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

	public int getProductQuantity() {
		return sc.getCantidad();
	}
}