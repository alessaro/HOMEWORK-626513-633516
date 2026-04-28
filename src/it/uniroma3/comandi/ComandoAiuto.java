package it.uniroma3.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;

public class ComandoAiuto implements Comando{

	@ Override
	public void esegui(Partita partita, IO io) {
		for(int i = 0; i < elencoComandi.length; i++) 
			io.mostraMessaggio(elencoComandi[i] + "\n");
	}

	@ Override
	public void setParametro(String parametro) {}
}
