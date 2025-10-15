package Aula10;

public class PessoaJuridica extends Funcionario2 {
	
	private double valorBruto;
	private double imposto;
	
	public PessoaJuridica(int id, String nome, String telefone, int matricula, String endereco, double valorBruto, double imposto) {
		super(id, nome, telefone, matricula, endereco);
		this.valorBruto = valorBruto;
		this.imposto = imposto;
	}
	
	public double calculoSalario() {
		return valorBruto - imposto;
	}
	
}
