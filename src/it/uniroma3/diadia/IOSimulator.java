package it.uniroma3.diadia;

public class IOSimulator implements IO{
	private String[] input;
	
	public IOSimulator() {
		input = new String[10];
	}

	@ Override
	public void mostraMessaggio(String messaggio) {
		System.out.println("\n" + messaggio + "\n");
	}

	@ Override
	public String leggiRiga() {
		for (int i = 0; i < this.input.length; i ++) {
			if (this.input[i] != null) {
				mostraMessaggio(this.input[i]);
				String rit = this.input[i];
				this.input[i] = null;
				return rit;
			}
		}
		return null;
	}
	
	public void setMessaggio(String[] msg) {
		this.input = msg;
	}
}
