package it.uniroma3.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.DiaDia;
import it.uniroma3.diadia.IOSimulator;
import it.uniroma3.diadia.Partita;

class IOSimulatorTest {
	DiaDia gioco;
	Partita partita;
	IOSimulator io;

	@BeforeEach
	void setUp() throws Exception {
		gioco = new DiaDia();
		io = new IOSimulator();
		partita = new Partita();
	}

	@Test
	void test() {
		String[] msg = {"vai ovest",
						"vai ovest",
		                "prendi lanterna",
		                "vai sud",
		                "posa lanterna",
		                "prendi pass",
		                "vai nord",
		                "posa pass",
		                "vai nord",
		                "vai nord"};
		io.setMessaggio(msg);
		gioco.gioca(io);
	}

}
