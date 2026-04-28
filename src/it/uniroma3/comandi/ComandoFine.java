package it.uniroma3.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;

public class ComandoFine implements Comando{

	@ Override
	public void esegui(Partita partita, IO io) {
		partita.setFinita();
		io.mostraMessaggio("Arrivederci");
	}

	@ Override
	public void setParametro(String parametro) {}
	
}
