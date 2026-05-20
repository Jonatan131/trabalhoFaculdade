package funcionarios;

public class FuncionarioComissionado {

    String nome;
    String matricula;

    final double salarioBase = 2000;
    double comissao;
    double salarioFinal;

    public FuncionarioComissionado(String nome, String matricula, double comissao){

        this.nome = nome;
        this.matricula = matricula;
        this.comissao = comissao;

        salarioFinal = salarioBase + comissao;
    }
    public void exibirResumo(){

        System.out.println("\nFUNCIONÁRIO COMISSIONADO");
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário Base: " + salarioBase);
        System.out.println("Comissão: " + comissao);
        System.out.println("Salário Final: " + salarioFinal);
    }
}