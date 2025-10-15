package Aula10;

public class Horista extends Funcionario2 {
	
	private double valorHora;
	private int quantidadeHoras;
	
	public Horista(int id, String nome, String telefone, int matricula, String endereco, double valorHora, int quantidadeHoras) {
		super(id, nome, telefone, matricula, endereco);
		this.valorHora = valorHora;
		this.quantidadeHoras = quantidadeHoras;
	}
	
	@Override
	public double calculoSalario() {
		return valorHora * quantidadeHoras;
	}

}
