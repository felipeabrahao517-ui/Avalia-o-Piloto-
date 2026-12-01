
package Aplicativos;
import java.io.IOException;
import java.util.Scanner;
import classes.Aeronave;
import classes.Pessoa;
import classes.Piloto;

public class appPilotos {
    public static void main(String[] args) throws InterruptedException, IOException {
        final int MAX_ELEMENTOS = 10;
        int opcao, qtdCadastrados = 0;
        Pessoa[] pilotos = new Pessoa[MAX_ELEMENTOS];
        Scanner in = new Scanner(System.in);

        do {
            System.out.println("\n****\nMENU\n****\n");
            System.out.println("1 - Cadastrar piloto");
            System.out.println("2 - Listar pilotos cadastrados");
            System.out.println("3 - Localizar piloto pelo CPF");
            System.out.println("4 - Cadastrar aeronave");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = in.nextInt();
            in.nextLine(); // Tira o ENTER que ficou na entrada na instrução anterior

            if (opcao == 1) {
                // Se não tem mais espaço no vetor, saio do cadastro
                if (qtdCadastrados == MAX_ELEMENTOS) {
                    System.out.println("\nNão há espaço para cadastrar novos pilotos.");
                    voltarMenu(in);
                    continue;
                }

                try {
                    Piloto novoPiloto = new Piloto();

                    System.out.print("Nome: ");
                    novoPiloto.setNome(in.nextLine());

                    System.out.print("CPF (11 dígitos): ");
                    novoPiloto.setCpf(in.nextLine());

                    System.out.print("Brevê: ");
                    novoPiloto.setBreve(in.nextLine());

                    pilotos[qtdCadastrados] = novoPiloto;
                    qtdCadastrados++;

                    System.out.println("\nPiloto cadastrado com sucesso.");
                } catch (IllegalArgumentException e) {
                    System.out.println("\nErro ao cadastrar piloto: " + e.getMessage());
                }

                voltarMenu(in);
            } else if (opcao == 2) {
                // Se não tem ninguém cadastrado no vetor, caio fora
                if (qtdCadastrados == 0) {
                    System.out.println("\nNão há pilotos cadastrados para exibir.");
                    voltarMenu(in);
                    continue;
                }

                System.out.println("\n--- PILOTOS CADASTRADOS ---");
                for (int i = 0; i < qtdCadastrados; i++) {
                    System.out.println(pilotos[i]);
                }

                voltarMenu(in);
            } else if (opcao == 3) {
                if (qtdCadastrados == 0) {
                    System.out.println("\nNão há pilotos cadastrados para localizar.");
                    voltarMenu(in);
                    continue;
                }

                System.out.print("\nDigite o CPF do piloto: ");
                String cpfBusca = in.nextLine().replaceAll("\\D", "");

                Pessoa encontrado = buscarPilotoPorCpf(pilotos, qtdCadastrados, cpfBusca);
                if (encontrado != null) {
                    System.out.println("\nPiloto localizado:");
                    System.out.println(encontrado);
                } else {
                    System.out.println("\nPiloto não encontrado.");
                }

                voltarMenu(in);
            } else if (opcao == 4) {
                // Se não tem ninguém cadastrado no vetor, caio fora
                if (qtdCadastrados == 0) {
                    System.out.println("\nSem pilotos, não há como cadastrar uma aeronave");
                    voltarMenu(in);
                    continue;
                }

                System.out.print("\nDigite o CPF do piloto: ");
                String cpfBusca = in.nextLine().replaceAll("\\D", "");

                Pessoa pessoaEncontrada = buscarPilotoPorCpf(pilotos, qtdCadastrados, cpfBusca);
                if (pessoaEncontrada == null || !(pessoaEncontrada instanceof Piloto)) {
                    System.out.println("\nPiloto não encontrado para o CPF informado.");
                    voltarMenu(in);
                    continue;
                }

                Piloto piloto = (Piloto) pessoaEncontrada;

                Aeronave aeronave = new Aeronave();
                System.out.print("Modelo da aeronave: ");
                aeronave.setModelo(in.nextLine());

                System.out.print("Número de série: ");
                aeronave.setNumeroSerie(in.nextLine());

                piloto.adicionarAeronave(aeronave);

                System.out.println("\nAeronave cadastrada com sucesso.");
                System.out.println(aeronave);
                voltarMenu(in);
            } else if (opcao != 0) {
                System.out.println("\nOpção inválida!");
            }
        } while (opcao != 0);

        System.out.println("Fim do programa!");

        in.close();
    }

    private static Pessoa buscarPilotoPorCpf(Pessoa[] pilotos, int qtdCadastrados, String cpfLimpo) {
        for (int i = 0; i < qtdCadastrados; i++) {
            if (pilotos[i] != null && pilotos[i].getCpf() != null && pilotos[i].getCpf().equals(cpfLimpo)) {
                return pilotos[i];
            }
        }
        return null;
    }

    private static void voltarMenu(Scanner in) throws InterruptedException, IOException {
        System.out.println("\nPressione ENTER para voltar ao menu.");
        in.nextLine();

        // Limpa toda a tela, deixando novamente apenas o menu
        if (System.getProperty("os.name").contains("Windows"))
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        else
            System.out.print("\033[H\033[2J");

        System.out.flush();
    } 
}
