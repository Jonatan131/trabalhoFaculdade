package folhaDePagamento;
import funcionarios.FuncionarioPadrao;
import funcionarios.FuncionarioComissionado;
import funcionarios.FuncionarioProducao;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static void exibirMenu(){

        System.out.println("   GESTÃO DE COLABORADORES   ");
        System.out.println("――――――――――――――――――");
        System.out.println(" 1 - Funcionário Padrão      ");
        System.out.println(" 2 - Funcionário Comissionado");
        System.out.println(" 3 - Funcionário Produção    ");
        System.out.println(" 4 - Gerar Folha             ");
        System.out.println(" 0 - Sair                    ");
        System.out.print("Selecione uma opção: ");
    }

    static String lerNome(Scanner sc){

        String nome;

        do {
            System.out.print("Nome: ");
            nome = sc.nextLine();

            if (nome.isEmpty()){
                System.out.println("Nome não pode ficar vazio.");
            }

        } while (nome.isEmpty());
        return nome;
    }

    static String lerMatricula(Scanner sc){

        String matricula;

        do {
            System.out.print("Matricula: ");
            matricula = sc.nextLine();

            if (matricula.isEmpty()){
                System.out.println("Matrícula inválida.");
            }

        } while (matricula.isEmpty());
        return matricula;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        ArrayList<FuncionarioPadrao> padrao = new ArrayList<>();
        ArrayList<FuncionarioComissionado> comissionado = new ArrayList<>();
        ArrayList<FuncionarioProducao> producao = new ArrayList<>();


        int opcao;

        do {
            exibirMenu();
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {

                case 1:

                    String nomePadrao = lerNome(sc);
                    String matriculaPadrao = lerMatricula(sc);

                    padrao.add(new FuncionarioPadrao(nomePadrao, matriculaPadrao));
                    System.out.println("Funcionário cadastrado!");
                    break;

                case 2:

                    String nomeComissionado = lerNome(sc);
                    String matriculaComissionado = lerMatricula(sc);

                    double vendas;

                    do{
                        System.out.print("Informe o valor das vendas: ");
                        vendas = Double.parseDouble(sc.nextLine());

                        if(vendas < 0){
                            System.out.println("Valor inválido.");
                        }

                    }while(vendas < 0);

                    double percentual;

                    do{
                        System.out.print("Informe o percentual da comissão: ");
                        percentual = Double.parseDouble(sc.nextLine());

                        if(percentual < 0){
                            System.out.println("Valor inválido.");
                        }

                    }while(percentual < 0);

                    double comissao = vendas * percentual / 100;

                    comissionado.add(new FuncionarioComissionado(
                            nomeComissionado,
                            matriculaComissionado,
                            comissao));

                    System.out.println("Funcionário cadastrado!");
                    break;

                case 3:

                    String nomeProducao = lerNome(sc);
                    String matriculaProducao = lerMatricula(sc);

                    int quantidade;

                    do{
                        System.out.print("Informe a quantidade de peças: ");
                        quantidade = Integer.parseInt(sc.nextLine());

                        if(quantidade < 0){
                            System.out.println("Valor inválido.");
                        }

                    }while(quantidade < 0);

                    double valorPeca;

                    do{
                        System.out.print("Informe o valor da peça: ");
                        valorPeca = Double.parseDouble(sc.nextLine());

                        if(valorPeca < 0){
                            System.out.println("Valor inválido.");
                        }

                    }while(valorPeca < 0);

                    producao.add(new FuncionarioProducao(
                            nomeProducao,
                            matriculaProducao,
                            quantidade,
                            valorPeca));

                    System.out.println("Funcionário cadastrado!");
                    break;

                case 4:

                    System.out.println("\n===== FOLHA DE PAGAMENTO =====");

                    int totalFuncionarios =
                            padrao.size() +
                            producao.size() +
                            comissionado.size();

                    System.out.println("Total de funcionários cadastrados: " + totalFuncionarios);

                    for (FuncionarioPadrao funcionario: padrao){
                        funcionario.exibirResumo();
                    }
                    for (FuncionarioProducao funcionario : producao){
                        funcionario.exibirResumo();
                    }
                    for (FuncionarioComissionado funcionario : comissionado){
                        funcionario.exibirResumo();
                    }
                    break;

                case 0:

                    System.out.println("Sistema Encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
        sc.close();
    }
}