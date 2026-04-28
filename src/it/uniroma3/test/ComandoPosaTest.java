package it.uniroma3.test;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.comandi.ComandoPosa;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class ComandoPosaTest {
	private ComandoPosa posa;
	private Attrezzo att1;
	private Partita partita;
	private IOConsole io;

	@BeforeEach
	void setUp() throws Exception {
		posa = new ComandoPosa();
		att1 = new Attrezzo("Prova", 1);
		partita = new Partita();
		io = new IOConsole();
	}

	@Test
	void test() {
		partita.getPlayer().getBorsa().addAttrezzo(att1);
		posa.setParametro("Prova");
		posa.esegui(partita, io);
		
		assertTrue(partita.getStanzaCorrente().hasAttrezzo("Prova"));
		
		assertFalse(partita.getStanzaCorrente().hasAttrezzo("Inesistente"));
		
		assertFalse(partita.getPlayer().getBorsa().hasAttrezzo("Prova"));
	}

}
