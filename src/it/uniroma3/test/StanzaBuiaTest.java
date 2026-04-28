package it.uniroma3.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.ambienti.StanzaBuia;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaBuiaTest {
	Stanza buia;
	Attrezzo illumina;

	@BeforeEach
	void setUp() throws Exception {
		buia = new StanzaBuia("Prova");
		illumina = new Attrezzo("Lanterna", 5);
	}

	@Test
	void test() {
		assertEquals("Qui c'è un buio pesto", buia.getDescrizione());
		
		buia.addAttrezzo(illumina);
		
		assertNotEquals("Qui c'è un buio pesto", buia.getDescrizione());
	}

}
