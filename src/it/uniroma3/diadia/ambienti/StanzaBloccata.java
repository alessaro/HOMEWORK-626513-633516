package it.uniroma3.diadia.ambienti;

public class StanzaBloccata extends Stanza{
	private String dir;
	private String att;

	public StanzaBloccata(String nome) {
		super(nome);
		att = "pass";
		dir = "nord";
	}
	
	@ Override
	public Stanza getStanzaAdiacente(String direzione) {
		if ( direzione.equals(dir) ) {
			if ( !this.hasAttrezzo(att) ) 
				return this;
			else return super.getStanzaAdiacente(dir);
		}
		else return super.getStanzaAdiacente(direzione);
	}
	
	@ Override
	public String getDescrizione() {
		if (this.hasAttrezzo(att)) {
			return super.getDescrizione() + "\nLa porta a " + dir + " pare si sia aperta!\n";
		}
		return super.getDescrizione() + "\nLa porta a " + dir + " pare sia chiusa, forse può "
				+ "essere aperta con un attrezzo";
	}

}
