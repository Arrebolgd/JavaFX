package com.example;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.IOException;
import java.io.ObjectInputStream;

@SuppressWarnings("serial")
public class EstadoTarjeta implements Serializable{


	private String nombre;
	private double precio;
	private int cantidad;
	private boolean botonHabilitado;
	private String rutaImagen;
	
	public String getNombre() {
		return nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public int getCantidad() {
		return cantidad;
	}

	public boolean isBotonHabilitado() {
		return botonHabilitado;
	}

	public String getRutaImagen() {
		return rutaImagen;
	}

	public EstadoTarjeta() {
		this("", 0.0, 0, false, "");
	}

	public EstadoTarjeta(String nombre, double precio, int cantidad, boolean botonHabilitado, String rutaImagen) {
		this.nombre = nombre;
		this.precio = precio;
		this.cantidad = cantidad;
		this.botonHabilitado = botonHabilitado;
		this.rutaImagen = rutaImagen;
	}
	
	public void guardarEstado(String rutaArchivo){
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))){
			
			oos.writeObject(this);
			
		} catch (IOException ioe) {
			System.out.println(ioe.getMessage());
			ioe.printStackTrace();
		}
	}
	
	public EstadoTarjeta cargarEstado(String rutaArchivo) {
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))){
			
			EstadoTarjeta estado = (EstadoTarjeta)ois.readObject();
			return estado;
			
		} catch (FileNotFoundException fnfe) { // Revisar excepciones padre/hijo -- Ej: IOException (puede capturar) FileNotFoundException
			fnfe.getMessage();
			fnfe.printStackTrace();
			
		} catch (IOException ioe) {
			ioe.getMessage();
			ioe.printStackTrace();
			
		} catch (ClassNotFoundException cnfe) {
			cnfe.getMessage();
			cnfe.printStackTrace();
		}
		return null;
	}
	
}
