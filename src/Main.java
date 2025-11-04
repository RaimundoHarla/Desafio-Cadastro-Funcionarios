import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Empresa empresa = new Empresa();
        DecimalFormat df = new DecimalFormat("R$ #,##0.00");

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n======================================");
            System.out.println("     SISTEMA DE FUNCIONÁRIOS");
            System.out.println("======================================");
            System.out.println("1 - Cadastrar Funcionário");
            System.out.println("2 - Listar Funcionários");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número.");
                sc.nextLine();
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("\nDigite o nome do funcionário: ");
                    String nome = sc.nextLine().trim();

                    if (nome.isEmpty()) {
                        System.out.println("Nome não pode ser vazio!");
                        break;
                    }

                    double salarioBase = 0.0;
                    boolean salarioValido = false;

                    while (!salarioValido) {
                        System.out.print("Digite o salário base: ");
                        try {
                            salarioBase = sc.nextDouble();
                            sc.nextLine();
                            if (salarioBase <= 0) {
                                System.out.println("O salário deve ser maior que zero!");
                            } else {
                                salarioValido = true;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Valor inválido! Digite um número válido.");
                            sc.nextLine();
                        }
                    }

                    System.out.println("\nEscolha o cargo:");
                    System.out.println("1 - Analista");
                    System.out.println("2 - Gerente");
                    System.out.println("3 - Diretor");
                    System.out.print("Opção: ");

                    int cargoOpcao = 0;
                    try {
                        cargoOpcao = sc.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("Opção inválida!");
                        sc.nextLine();
                        break;
                    }

                    Funcionario novoFuncionario = null;

                    switch (cargoOpcao) {
                        case 1:
                            novoFuncionario = new Analista(nome, salarioBase);
                            break;
                        case 2:
                            novoFuncionario = new Gerente(nome, salarioBase);
                            break;
                        case 3:
                            novoFuncionario = new Diretor(nome, salarioBase);
                            break;
                        default:
                            System.out.println("Cargo inválido!");
                            break;
                    }

                    if (novoFuncionario != null) {
                        empresa.adicionarFuncionario(novoFuncionario);
                    }
                    break;

                case 2:
                    System.out.println("\nLista de Funcionários:");
                    for (Funcionario f : empresa.getFuncionarios()) {
                        System.out.println("Nome: " + f.getNome()
                                + " | Cargo: " + f.getCargo()
                                + " | Salário Final: " + df.format(f.calcularSalarioFinal()));
                    }
                    break;

                case 0:
                    System.out.println("\nEncerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        sc.close();
    }
}
