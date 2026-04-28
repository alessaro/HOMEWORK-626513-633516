package it.uniroma3.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPosa implements Comando{
	private String param;

	@Override
	public void esegui(Partita partita, IO io) {
		if (param == null) {
			io.mostraMessaggio("Inserisci un oggetto");
			return;
		}
		if (partita.getStanzaCorrente().addAttrezzo(partita.getPlayer().getBorsa().getAttrezzo(param)) && 
				partita.getPlayer().getBorsa().getAttrezzo(param) != null) {
			partita.getPlayer().getBorsa().removeAttrezzo(param);
			io.mostraMessaggio("Oggetto posato");
		}
		else io.mostraMessaggio("Impossibile posare l'oggetto");
	}

	@Override
	public void setParametro(String parametro) {
		this.param = parametro;
	}
}
