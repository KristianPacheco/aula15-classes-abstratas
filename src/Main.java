import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = null;
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        boolean continua = false;
        do{
            System.out.println("Selecione uma opção do menu\n1-Cadastrar Funcionário\n2-Exibir Funcionários\n3-Encerrar");
            int menu = teclado.nextInt();
            teclado.nextLine();
            switch (menu){
                case 1:
                    //DONE - CADASTRAR FUNCIONÁRIO
                    cadastrarFuncionario(funcionario, funcionarios, teclado);
                    continua = true;
                    break;
                case 2:
                    //TODO - EXIBIR FUNCIONÁRIOS
                    exibirFuncionarios(funcionarios);
                    continua = true;
                    break;
                case 3:
                    System.out.println("Encerrando");
                    continua = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    continua = true;
                    break;
            }
        }while (continua);
    }

    private static void exibirFuncionarios(ArrayList<Funcionario> funcionarios) {
        for (Funcionario funcionarioAtual : funcionarios){
            System.out.println(funcionarioAtual);
        }
    }

    private static void cadastrarFuncionario(Funcionario funcionario, ArrayList<Funcionario> funcionarios, Scanner teclado) {
        System.out.println("Informe o nome do funcionário: ");
        String nome = teclado.nextLine();
        System.out.println("Informe a matrícula do funcionário: ");
        String matricula = teclado.nextLine();
        System.out.println("Informe o salário do funcionário: ");
        double salario = teclado.nextDouble();
        System.out.println("Informe o cargo do funcionário\n1-Gerente\n2-Desenvolvedor\n3-Atendente");
        int tipoFuncionario = teclado.nextInt();
        switch (tipoFuncionario){
            case 1:
                System.out.println("Possui cartão corporativo?\n1-Sim\n2-Não");
                int opcaoCartao = teclado.nextInt();
                if(opcaoCartao == 1) {
                    funcionario = new Gerente(nome, matricula, salario, "Gerente", true);
                }else{
                    funcionario = new Gerente(nome, matricula, salario, "Gerente", false);
                }
                funcionarios.add(funcionario);
                break;
            case 2:
                System.out.println("Possui computador corporativo?\n1-Sim\n2-Não");
                int opcaoComputador = teclado.nextInt();
                if(opcaoComputador == 1){
                    funcionario = new Desenvolvedor(nome, matricula, salario, "Desenvolvedor", true);
                }else{
                    funcionario = new Desenvolvedor(nome, matricula, salario, "Desenvolvedor", false);
                }
                funcionarios.add(funcionario);
                break;
            case 3:
                System.out.println("Possui celular corporativo?\n1-Sim\n2-Não");
                int opcaoCelular = teclado.nextInt();
                if(opcaoCelular == 1){
                    funcionario = new Atendente(nome, matricula, salario, "Atendente", true);
                }else{
                    funcionario = new Atendente(nome, matricula, salario, "Atendente", false);
                }
                funcionarios.add(funcionario);
                break;
            default:
                System.out.println("Opção inválida!");
                break;
        }
    }

}