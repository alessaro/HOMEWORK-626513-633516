package it.uniroma3.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.StanzaMagica;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaMagicaTest {
	private StanzaMagica stanza;
	private Attrezzo att;
	private Attrezzo magico;

	@BeforeEach
	void setUp() throws Exception {
		stanza = new StanzaMagica("Prova");
		att = new Attrezzo("Prova", 3);
		magico = new Attrezzo ("Magico", 5);
	}

	@Test
	void testAddAttrezzo() {
		stanza.addAttrezzo(att);
		stanza.addAttrezzo(att);
		stanza.addAttrezzo(magico);
		
		assertFalse(stanza.hasAttrezzo("Magico"));
		assertTrue(stanza.hasAttrezzo("ocigaM"));
		assertEquals(10, stanza.getAttrezzo("ocigaM").getPeso());
	}

}
