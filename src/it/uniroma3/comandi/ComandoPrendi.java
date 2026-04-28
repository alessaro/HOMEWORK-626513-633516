package it.uniroma3.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPrendi implements Comando{
	
	private String param;

	@Override
	public void esegui(Partita partita, IO io) {
		if (param == null) {
			io.mostraMessaggio("Inserisci un oggetto");
			return;
		}
		for (Attrezzo a : partita.getStanzaCorrente().getAttrezzi()) {
			if ( a != null && a.getNome().equals(param) ) {
				if (partita.getPlayer().getBorsa().addAttrezzo(a)) {
					partita.getPlayer().getBorsa().addAttrezzo(partita.getStanzaCorrente().removeAttrezzo(param));
					io.mostraMessaggio("Oggetto preso");
					return;
				}
				else {
					io.mostraMessaggio("Non puoi prendere l'oggetto");
					return;
				}
			}
		}
		io.mostraMessaggio("Oggetto inesistente");
	}

	@Override
	public void setParametro(String parametro) {
		this.param = parametro;
	}
	
}
