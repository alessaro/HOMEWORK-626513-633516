package it.uniroma3.diadia.ambienti;

public class StanzaBuia extends Stanza{
	private String illumina;

	public StanzaBuia(String nome) {
		super(nome);
		this.illumina = "lanterna";
	}
	
	@ Override
	public String getDescrizione() {
		if ( !this.hasAttrezzo(illumina) )
			return this.getNome() + " ma qui c'è un buio pesto";
		else return super.getDescrizione();
	}

}
