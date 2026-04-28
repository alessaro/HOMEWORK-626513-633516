package it.uniroma3.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.comandi.ComandoPrendi;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class ComandoPrendiTest {
	Partita partita;
	Attrezzo attrezzo;
	ComandoPrendi prendi;
	private IOConsole io;

	@BeforeEach
	void setUp() throws Exception {
		partita = new Partita();
		attrezzo = new Attrezzo("Prova", 1);
		prendi = new ComandoPrendi();
		io = new IOConsole();
	}

	@Test
	void test() {
		partita.getStanzaCorrente().addAttrezzo(attrezzo);
		prendi.setParametro("Prova");
		prendi.esegui(partita, io);
		
		assertTrue(partita.getPlayer().getBorsa().hasAttrezzo("Prova"));
		
		assertFalse(partita.getPlayer().getBorsa().hasAttrezzo("Inesistente"));
		
		assertFalse(partita.getStanzaCorrente().hasAttrezzo("Prova"));
	}

}
