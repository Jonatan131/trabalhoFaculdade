package funcionarios;

public class FuncionarioProducao {

    String nome;
    String matricula;

    final double salarioBase = 2000;
    int quantidadePecas;
    double valorPeca;
    double produtividade;
    double salarioFinal;

    public FuncionarioProducao(String nome, String matricula, int quantidadePecas, double valorPeca){

        this.nome = nome;
        this.matricula = matricula;
        this.quantidadePecas = quantidadePecas;
        this.valorPeca = valorPeca;

        produtividade = quantidadePecas * valorPeca;
        salarioFinal = salarioBase + produtividade;
    }
    public void exibirResumo(){

        System.out.println("\nFUNCIONÁRIO PRODUÇÃO");
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário Base: " + salarioBase);
        System.out.println("Produtividade: " + produtividade);
        System.out.println("Salário Final: " + salarioFinal);
    }
}
