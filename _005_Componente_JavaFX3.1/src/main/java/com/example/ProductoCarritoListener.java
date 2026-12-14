package com.example;

@FunctionalInterface
public interface ProductoCarritoListener {
	void onProductoAgregado(String nombre, double precioUnitario, int cantidad);
}
