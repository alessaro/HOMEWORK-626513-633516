package it.uniroma3.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoGuarda implements Comando{

	@ Override
	public void esegui(Partita partita, IO io) {
		io.mostraMessaggio("Ti trovi in " + partita.getStanzaCorrente().getDescrizione() + ", hai a disposizione "
				+ partita.getPlayer().getCfu() + " CFU.");
	}

	@ Override
	public void setParametro(String parametro) {}
}
