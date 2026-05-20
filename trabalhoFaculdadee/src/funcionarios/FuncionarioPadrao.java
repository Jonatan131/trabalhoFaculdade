package funcionarios;

public class FuncionarioPadrao {

    String nome;
    String matricula;

    final double salarioBase = 2000;
    double salarioFinal;

    public FuncionarioPadrao(String nome, String matricula){

        this.nome = nome;
        this.matricula = matricula;
        salarioFinal = salarioBase;
    }
    public void exibirResumo(){

        System.out.println("\nFUNCIONÁRIO PADRÃO");
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário Base: " + salarioBase);
        System.out.println("Salário Final: " + salarioFinal);
    }
}