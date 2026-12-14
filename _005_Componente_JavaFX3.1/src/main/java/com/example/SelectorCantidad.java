package com.example;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class SelectorCantidad extends HBox{

	private final double WIDTH = 100;
	
	private int quantity;
	
	private Button btnMas;
	private Button btnMenos;
	private Label lblCantidad;
	
	public SelectorCantidad() {
		btnMas = new Button();
		btnMenos = new Button();
		lblCantidad = new Label();
		quantity = 1;
		
		thisStyle();
		btnStyle();
		lblStyle();
		updatelblNumber();
		
		this.getChildren().addAll(btnMas, lblCantidad, btnMenos);
		
		btnActions();
	}
	public SelectorCantidad(int quantity) {
		btnMas = new Button();
		btnMenos = new Button();
		lblCantidad = new Label();
		this.quantity = quantity;
		
		thisStyle();
		btnStyle();
		lblStyle();
		updatelblNumber();
		
		this.getChildren().addAll(btnMas, lblCantidad, btnMenos);
		
		btnActions();
	}
	
	// Styles
	private void thisStyle() {
		this.setPrefWidth(WIDTH);
		this.setMinWidth(WIDTH);
		this.setMaxWidth(WIDTH);
		this.setAlignment(Pos.CENTER);
		this.setStyle("-fx-background-color: #fafbfd; " + "-fx-background-radius: 6px; " + "-fx-padding: 5px; "
				+ "-fx-border-color: #ccccce; " + "-fx-border-radius: 6px;");
		this.setSpacing(10);
	}
	private void btnStyle() {
		String style = "-fx-background-color: #ccccce; -fx-background-radius: 6px; -fx-padding: 5px; -fx-border-color: #ccccce; -fx-border-radius: 6px; -fx-font-weight: bold;";
		
		btnMas.setStyle(style);
		btnMas.setText("+");
		
		btnMenos.setStyle(style);
		btnMenos.setText("-");
	}
	private void lblStyle() {
		String style = "-fx-font-weight: bold;";
		
		lblCantidad.setStyle(style);
	}
	
	// Functions
	private void btnActions() {
		btnMas.setOnAction(_ -> addQuantity());
		btnMenos.setOnAction(_ -> substractQuantity());
	}
	// button duplication
	public Button getbtnPlus() {
		return btnMas;
	}
	public Button getbtnMinus() {
		return btnMenos;
	}
	
	// quantity manipulation
	public void addQuantity() {
		quantity++;
		updatelblNumber();
	}
	public void substractQuantity() {
		if(quantity > 1) {
			quantity--;
			updatelblNumber();
		}
	}
	
	public void updatelblNumber() {
		lblCantidad.setText(String.valueOf(this.quantity));
	}
	public int getCantidad() {
		return quantity;
	}
	public void setCantidad(int quantity) {
		this.quantity = quantity;
		updatelblNumber();
	}
}
