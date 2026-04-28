package it.uniroma3.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.ambienti.StanzaBloccata;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaBloccataTest {
	Stanza bloccata, obiettivo;
	Attrezzo pass;

	@BeforeEach
	void setUp() throws Exception {
		bloccata = new StanzaBloccata("Prova");
		obiettivo = new Stanza("Main");
		pass = new Attrezzo("Pass", 1);
	}

	@Test
	void test() {
		obiettivo.impostaStanzaAdiacente("Sud", bloccata);
		bloccata.impostaStanzaAdiacente("Nord", obiettivo);
		
		assertEquals(bloccata, bloccata.getStanzaAdiacente("Nord"));
		assertEquals("La porta a " + "Nord" + " pare sia chiusa, forse può essere aperta con un attrezzo",
					bloccata.getDescrizione());
		
		bloccata.addAttrezzo(pass);
		
		assertEquals(obiettivo, bloccata.getStanzaAdiacente("Nord"));
		assertEquals("Pare che la porta a " + "Nord" + " sia aperta",
					bloccata.getDescrizione());
		
	}

}
