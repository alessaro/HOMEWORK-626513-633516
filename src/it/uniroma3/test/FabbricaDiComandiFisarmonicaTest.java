package it.uniroma3.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.comandi.Comando;
import it.uniroma3.comandi.FabbricaDiComandiFisarmonica;

class FabbricaDiComandiFisarmonicaTest {
	private FabbricaDiComandiFisarmonica fabb;

	@BeforeEach
	void setUp() throws Exception {
		fabb = new FabbricaDiComandiFisarmonica();
	}

	@SuppressWarnings("unused")
	@Test
	void testCostruisciComando() {
		Comando posa = fabb.costruisciComando("Posa Martello");
		assertEquals("Posa", fabb.getNome());
		assertEquals("Martello", fabb.getParametro());
		
		Comando prendi = fabb.costruisciComando("Prendi Martello");
		assertEquals("Prendi", fabb.getNome());
		assertEquals("Martello", fabb.getParametro());
		
		Comando aiuto = fabb.costruisciComando("Aiuto");
		assertEquals("Aiuto", fabb.getNome());
	}

}
