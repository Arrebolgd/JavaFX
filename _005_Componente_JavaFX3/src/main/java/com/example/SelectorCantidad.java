package com.example;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class SelectorCantidad extends HBox{

	private final double WIDTH = 100;
	
	private int quantity;
	
	private Button btnPlus;
	private Button btnMinus;
	private Label lblNumber;
	
	public SelectorCantidad() {
		btnPlus = new Button();
		btnMinus = new Button();
		lblNumber = new Label();
		quantity = 1;
		
		thisStyle();
		btnStyle();
		lblStyle();
		updatelblNumber();
		
		this.getChildren().addAll(btnPlus, lblNumber, btnMinus);
		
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
		
		btnPlus.setStyle(style);
		btnPlus.setText("+");
		
		btnMinus.setStyle(style);
		btnMinus.setText("-");
	}
	private void lblStyle() {
		String style = "-fx-font-weight: bold;";
		
		lblNumber.setStyle(style);
	}
	
	// Functions
	private void btnActions() {
		btnPlus.setOnAction(_ -> addQuantity());
		btnMinus.setOnAction(_ -> substractQuantity());
	}
	// button duplication
	public Button getbtnPlus() {
		return btnPlus;
	}
	public Button getbtnMinus() {
		return btnMinus;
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
	private void updatelblNumber() {
		lblNumber.setText(String.valueOf(quantity));
	}
	public int getQuantity() {
		return quantity;
	}
}
