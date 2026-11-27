import java.util.Scanner;

public class Cinema {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] assentos = new int[8][6];
        int ocupados = 0;
        int opcao;

        do {
            System.out.println("\n=== Cinema ===");
            System.out.println("1 - Ver mapa das cadeiras");
            System.out.println("2 - Reservar uma cadeira");
            System.out.println("3 - Cancelar uma reserva");
            System.out.println("4 - Ver taxa de ocupação");
            System.out.println("5 - Ver lugares disponíveis");
            System.out.println("0 - Sair");
            System.out.print("O que você deseja fazer? ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n0 = disponível | 1 = ocupado\n");
                    System.out.print("           ");
                    for (int j = 0; j < 6; j++) {
                        System.out.printf("%3d", j + 1);
                    }
                    System.out.println();
                    for (int i = 0; i < 8; i++) {
                        System.out.printf("Fileira %d: ", i + 1);
                        for (int j = 0; j < 6; j++) {
                            System.out.printf("%3d", assentos[i][j]);
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                case 3:
                    System.out.print("Qual a fileira (1 a 8)? ");
                    int fileira = sc.nextInt();
                    System.out.print("Qual a cadeira (1 a 6)? ");
                    int cadeira = sc.nextInt();

                    if (fileira < 1 || fileira > 8 || cadeira < 1 || cadeira > 6) {
                        System.out.println("Essa cadeira não existe. Tente novamente.");
                    } else if (opcao == 2) {
                        if (assentos[fileira - 1][cadeira - 1] == 0) {
                            assentos[fileira - 1][cadeira - 1] = 1;
                            ocupados++;
                            System.out.println("Reserva feita! Bom filme!");
                        } else {
                            System.out.println("Que pena, essa cadeira já está ocupada.");
                        }
                    } else {
                        if (assentos[fileira - 1][cadeira - 1] == 1) {
                            assentos[fileira - 1][cadeira - 1] = 0;
                            ocupados--;
                            System.out.println("Reserva cancelada com sucesso.");
                        } else {
                            System.out.println("Essa cadeira não está reservada.");
                        }
                    }
                    break;

                case 4:
                    double taxa = ocupados * 100.0 / 48;
                    System.out.printf("Taxa de ocupação: %.1f%%%n", taxa);
                    break;

                case 5:
                    System.out.println("Lugares disponíveis: " + (48 - ocupados));
                    break;

                case 0:
                    System.out.println("Obrigado pela visita. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }
}
