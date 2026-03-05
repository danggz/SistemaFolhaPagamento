import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        int opcao;

        do {

            System.out.println("===== MENU =====");
            System.out.println("1 - Cadastrar funcionário padrão");
            System.out.println("2 - Cadastrar funcionário comissionado");
            System.out.println("3 - Cadastrar funcionário produção");
            System.out.println("4 - Gerar folha de pagamento");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao) {

                case 1:

                    System.out.print("Registro: ");
                    int r1 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String n1 = sc.nextLine();

                    funcionarios.add(new Funcionario(r1, n1));

                    break;

                case 2:

                    System.out.print("Registro: ");
                    int r2 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String n2 = sc.nextLine();

                    System.out.print("Total de vendas: ");
                    double vendas = sc.nextDouble();

                    System.out.print("Percentual de comissão: ");
                    double perc = sc.nextDouble();

                    funcionarios.add(new FuncionarioComissionado(r2, n2, vendas, perc));

                    break;

                case 3:

                    System.out.print("Registro: ");
                    int r3 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String n3 = sc.nextLine();

                    System.out.print("Valor por peça: ");
                    double valor = sc.nextDouble();

                    System.out.print("Quantidade produzida: ");
                    int qtd = sc.nextInt();

                    funcionarios.add(new FuncionarioProducao(r3, n3, valor, qtd));

                    break;

                case 4:

                    System.out.println("=== FOLHA DE PAGAMENTO ===");

                    for(Funcionario f : funcionarios) {
                        System.out.println(f);
                    }

                    break;

                case 0:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while(opcao != 0);

        sc.close();
    }
}