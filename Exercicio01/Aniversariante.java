package Exercicio01;

public class Aniversariante {
	private String nome;
	private DataAniversario dataAniversario;
	private int dia;
	private int mes;
	
	//gets e sets...

	public Aniversariante (String nome, DataAniversario dataAniversario) {
		this.nome = nome;
		this.dataAniversario = dataAniversario;
	}

	public Aniversariante (String nome, int dia, int mes) {
		this.nome = nome;
		this.dia = dia; 
		this.mes = mes;
	}

	public boolean equals(Object niver) {
    if (niver instanceof Aniversariante) {
        Aniversariante outroAniversariante = (Aniversariante) niver;

        return this.nome.equals(outroAniversariante.nome)
                && this.dataAniversario.equals(outroAniversariante.dataAniversario);
    }

    return false;
}
}
