import java.util.InputMismatchException;
import java.util.Scanner;

public class menu {

    private static Scanner scanner = new Scanner(System.in);
    private static cofrinho cofrinho = new cofrinho();

    public static void main(String[] args) {
        exibirMenuPrincipal();
    }

    // aqui onde mostro o menu para o usuário com as opções e a lógica onde se a
    // opção for diferente de 5, ele vai estar sempre executando
    private static void exibirMenuPrincipal() {
        int opcao;
        do {
            System.out.println("\n===== Money Safe do Vinicius Denardin =====");
            System.out.println("1 - Adicionar Moeda");
            System.out.println("2 - Remover Moeda");
            System.out.println("3 - Listar Moedas");
            System.out.println("4 - Calcular Total Convertido para Real");
            System.out.println("5 - Encerrar");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // ir para a nova linha

                switch (opcao) {
                    case 1:
                        adicionarMoedaMenu();
                        break;
                    case 2:
                        removerMoedaMenu(); // aqui chamada ao novo método
                        break;
                    case 3:
                        cofrinho.listarMoedas();
                        break;
                    case 4:
                        double total = cofrinho.calcularTotalConvertido();
                        System.out.printf("\nO total no cofrinho convertido para Real é: R$ %.2f\n", total);
                        break;
                    case 5:
                        System.out.println(
                                "Obrigado por usar o Money Safe. Até a próxima!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); // limpo a linha
                opcao = 0;
            }
        } while (opcao != 5);
    }

    // aqui onde faço a lógica para adicionar a moeda para o Money Safe
    private static void adicionarMoedaMenu() {
        System.out.println("\n--- Adicionar Moeda ao Money Safe ---");
        System.out.println("1 - Real");
        System.out.println("2 - Dólar");
        System.out.println("3 - Euro");
        System.out.print("Escolha o tipo de moeda: ");

        try {
            int tipo = scanner.nextInt();
            System.out.print("Digite o valor da moeda: ");
            double valor = scanner.nextDouble();

            moeda novaMoeda = null;

            switch (tipo) {
                case 1:
                    novaMoeda = new real(valor);
                    break;
                case 2:
                    novaMoeda = new dolar(valor);
                    break;
                case 3:
                    novaMoeda = new euro(valor);
                    break;
                default:
                    System.out.println("Tipo de moeda inválido.");
                    return;
            }

            cofrinho.adicionar(novaMoeda);
            System.out.println("Moeda adicionada com sucesso!");

        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Certifique-se de digitar números para o valor.");
            scanner.nextLine();
        }
    }

    // criei um novo método: aqui listo as moedas com índices e removo pelo índice

    private static void removerMoedaMenu() {
        System.out.println("\n--- Remover Moeda do Money Safe---");

        // 1º - verifico se tem moedas
        if (cofrinho.estaVazio()) {
            System.out.println("O cofrinho está vazio. Não há moedas para remover.");
            return;
        }

        // 2º - lista as moedas com seus índices
        cofrinho.listarMoedas();

        try {
            System.out.print("Digite o NÚMERO da moeda que deseja remover: ");
            int indiceRemover = scanner.nextInt();
            scanner.nextLine();

            // o usuário pode digitar 1, 2, 3... mas o ArrayList usa 0, 1, 2...
            int indiceLista = indiceRemover - 1;

            // 3º - ao tentar remover e verifica o resultado
            boolean removido = cofrinho.removerPorIndice(indiceLista);

            if (removido) {
                System.out.println("Moeda removida com sucesso: " + indiceRemover);
            } else {
                System.out.println("ERRO: O número " + indiceRemover + " não corresponde a nenhuma moeda no cofrinho.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite apenas o número da moeda.");
            scanner.nextLine();
        }
    }
}