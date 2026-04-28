package it.uniroma3.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;

public class ComandoNonValido implements Comando{

	@ Override
	public void esegui(Partita partita, IO io) {
		io.mostraMessaggio("Comando non valido");
	}

	@ Override
	public void setParametro(String parametro) {}

}
