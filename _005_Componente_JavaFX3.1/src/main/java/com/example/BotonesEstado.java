package com.example;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class BotonesEstado extends HBox{
	
	private Button btnGuardar;
	private Button btnCargar;
	
	public BotonesEstado() {
		btnGuardar = new Button();
		btnCargar = new Button();
		
		thisStyle();
		btnStyle();
		
		
		
		this.getChildren().addAll(btnGuardar, btnCargar);
	}
	
	public void thisStyle() {
		this.setSpacing(30);
		this.setAlignment(Pos.CENTER);
		this.setStyle("-fx-background-color: #E6F4DAFF; " + "-fx-background-radius: 10px; " + "-fx-padding: 10px; "
				+ "-fx-border-color: #B7CBB0FF; " + "-fx-border-radius: 10px;");
	}
	
	public void btnStyle() {
		// Guardar
		this.btnGuardar = new Button("Guardar");
		this.btnGuardar.setMaxWidth(250);
		this.btnGuardar.setStyle(
				"-fx-background-color: #1976d2; " + 
				"-fx-text-fill: white; " + 
				"-fx-font-weight: bold; " + 
				"-fx-background-radius: 5px;"
				);
		// Mejora adicional: cambiar estilo del botón al pasar el ratón por encima
		this.btnGuardar.setOnMouseEntered(_ -> {
			this.btnGuardar.setStyle(
					"-fx-background-color: #2196F3; " + 
					"-fx-text-fill: white; " + 
					"-fx-font-weight: bold; " + 
					"-fx-background-radius: 5px; " + 
					"-fx-cursor: hand;"
					);
		});
		// Mejora adicional: reiniciar estilo al salir
		this.btnGuardar.setOnMouseExited(_ -> {
			this.btnGuardar.setStyle("-fx-background-color: #1976d2; " + "-fx-text-fill: white; "
					+ "-fx-font-weight: bold; " + "-fx-background-radius: 5px;");
		});
		
		// Cargar
		this.btnCargar = new Button("Cargar");
		this.btnCargar.setMaxWidth(250);
		this.btnCargar.setStyle(
				"-fx-background-color: #1976d2; " + 
				"-fx-text-fill: white; " + 
				"-fx-font-weight: bold; " + 
				"-fx-background-radius: 5px;"
				);
		// Mejora adicional: cambiar estilo del botón al pasar el ratón por encima
		this.btnCargar.setOnMouseEntered(_ -> {
			this.btnCargar.setStyle(
					"-fx-background-color: #2196F3; " + 
					"-fx-text-fill: white; " + 
					"-fx-font-weight: bold; " + 
					"-fx-background-radius: 5px; " + 
					"-fx-cursor: hand;"
					);
		});
		// Mejora adicional: reiniciar estilo al salir
		this.btnCargar.setOnMouseExited(_ -> {
			this.btnCargar.setStyle("-fx-background-color: #1976d2; " + "-fx-text-fill: white; "
					+ "-fx-font-weight: bold; " + "-fx-background-radius: 5px;");
		});
	}

	public void setOnGuardar(Runnable accion) {
		btnGuardar.setOnAction(_ -> accion.run());
	}
	public void setOnCargar(Runnable accion) {
		btnCargar.setOnAction(_ -> accion.run());
	}

}
