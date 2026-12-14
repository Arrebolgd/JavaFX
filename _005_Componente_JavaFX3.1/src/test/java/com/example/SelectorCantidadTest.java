package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import javafx.application.Platform;
import javafx.scene.control.Button;

public class SelectorCantidadTest {

	@BeforeAll
	static void iniciarJavaFX() {
	    Platform.startup(() -> {});
	}
	
	@Test
	void probarCantidadInicial() {
		SelectorCantidad s = new SelectorCantidad(3);
		assertEquals(3, s.getCantidad());
	}
	@Test
	void probarSetCantidad() {
		
		SelectorCantidad selector = new SelectorCantidad(3);
		selector.setCantidad(5);
		
		assertEquals(5, selector.getCantidad());
	}
	@Test
	void probarBotonMas() {
		SelectorCantidad selector = new SelectorCantidad(1);
		Button btnMas = (Button) selector.getChildren().get(0);
		
		btnMas.fire();
		assertEquals(2, selector.getCantidad());
	}
	@Test
	void probarBotonMenos() {
		SelectorCantidad selector = new SelectorCantidad(10);
		Button btnMenos = (Button) selector.getChildren().get(2);
		
		for (int i = 10-1; i > 0; i--) {
			btnMenos.fire();
			assertEquals(i, selector.getCantidad());
		}
		
		btnMenos.fire();
		assertEquals(1, selector.getCantidad());
	}
	
	
	
	
	
	
	
	
}
