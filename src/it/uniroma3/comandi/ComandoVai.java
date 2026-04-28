package it.uniroma3.comandi;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;

public class ComandoVai implements Comando{
	private String direzione;
	
	@ Override
	public void setParametro(String parametro) {
		this.direzione = parametro;
	}
	
	@ Override
	public void esegui(Partita partita, IO io) {
		Stanza corrente = partita.getStanzaCorrente();
		Stanza next = corrente.getStanzaAdiacente(this.direzione);
		
		if (this.direzione == null)
			io.mostraMessaggio("Inserisci una direzione\n");

		else if (next == null)
			io.mostraMessaggio("Direzione inesistente\n");
		
		else {
			partita.setStanzaCorrente(next);
			io.mostraMessaggio("Ti trovi in " + partita.getStanzaCorrente().getNome());
			partita.getPlayer().setCfu( partita.getPlayer().getCfu() - 1 );
		}
	}
}