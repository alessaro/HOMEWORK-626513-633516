package it.uniroma3.diadia.ambienti;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Labirinto {
	private Stanza entrata;
	private Stanza uscita;
	
	public Labirinto() {
		init();
	}
	
	private void init() {
		Attrezzo lanterna = new Attrezzo("lanterna", 3);
		Attrezzo osso = new Attrezzo("osso", 1);
		Attrezzo pass = new Attrezzo("pass", 1);
		
		Stanza atrio = new StanzaBloccata("Atrio");	// A nord la bloccata, serve il pass per aprirla
		Stanza aulaN11 = new Stanza("Aula N11");
		Stanza aulaN10 = new StanzaBuia("Aula N10");
		Stanza laboratorio = new Stanza("Laboratorio Campus");
		Stanza biblioteca = new Stanza("Biblioteca");
		
		atrio.impostaStanzaAdiacente("nord", biblioteca);
		atrio.impostaStanzaAdiacente("est", aulaN11);
		atrio.impostaStanzaAdiacente("sud", aulaN10);
		atrio.impostaStanzaAdiacente("ovest", laboratorio);
		
		aulaN11.impostaStanzaAdiacente("est", laboratorio);
		aulaN11.impostaStanzaAdiacente("ovest", atrio);
		
		aulaN10.impostaStanzaAdiacente("nord", atrio);
		aulaN10.impostaStanzaAdiacente("est", aulaN11);
		aulaN10.impostaStanzaAdiacente("ovest", laboratorio);
		
		laboratorio.impostaStanzaAdiacente("est", atrio);
		laboratorio.impostaStanzaAdiacente("ovest", aulaN11);
		
		biblioteca.impostaStanzaAdiacente("sud", atrio);
		
		atrio.addAttrezzo(lanterna);
		biblioteca.addAttrezzo(osso);
		aulaN10.addAttrezzo(pass);
		
		setEntrata(laboratorio);
		setUscita(biblioteca);
	}
	
	public void setEntrata(Stanza entrata) {
		this.entrata = entrata;
	}
	
	public void setUscita(Stanza uscita) {
		this.uscita = uscita;
	}
	
	public Stanza getEntrata() {
		return this.entrata;
	}
	
	public Stanza getUscita() {
		return this.uscita;
	}
}
