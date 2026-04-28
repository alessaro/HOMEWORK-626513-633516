package it.uniroma3.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.comandi.ComandoVai;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

class ComandoVaiTest {
	private ComandoVai vai;
	private Partita partita;
	private IOConsole io;

	@BeforeEach
	void setUp() throws Exception {
		vai = new ComandoVai();
		partita = new Partita();
		io = new IOConsole();
	}

	@Test
	void test() {
		Stanza expected = partita.getStanzaCorrente().getStanzaAdiacente("est");
		vai.setParametro("est");
		vai.esegui(partita, io);
		assertEquals(expected, partita.getStanzaCorrente());
		
		expected = partita.getStanzaCorrente().getStanzaAdiacente("ovest");
		vai.setParametro("ovest");
		vai.esegui(partita, io);
		assertEquals(expected, partita.getStanzaCorrente());
	}

}
