import java.util.Scanner;

public class Estacionamento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] vagas = new int[5][10];
        int opcao;

        do {
            System.out.println("\n=== Estacionamento ===");
            System.out.println("1 - Ver mapa de vagas");
            System.out.println("2 - Quantas vagas estão livres?");
            System.out.println("3 - Quantas vagas estão ocupadas?");
            System.out.println("4 - Fileira com mais veículos");
            System.out.println("5 - Alterar uma vaga");
            System.out.println("0 - Sair");
            System.out.print("O que você deseja fazer? ");
            opcao = sc.nextInt();

            int ocupadas = 0;
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 10; j++) {
                    ocupadas += vagas[i][j];
                }
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n0 = livre | 1 = ocupada\n");
                    System.out.print("           ");
                    for (int j = 0; j < 10; j++) {
                        System.out.printf("%3d", j + 1);
                    }
                    System.out.println();
                    for (int i = 0; i < 5; i++) {
                        System.out.printf("Fileira %d: ", i + 1);
                        for (int j = 0; j < 10; j++) {
                            System.out.printf("%3d", vagas[i][j]);
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.println("Vagas livres: " + (50 - ocupadas));
                    break;

                case 3:
                    System.out.println("Vagas ocupadas: " + ocupadas);
                    break;

                case 4:
                    int maior = 0;
                    int fileiraCheia = 0;
                    for (int i = 0; i < 5; i++) {
                        int carros = 0;
                        for (int j = 0; j < 10; j++) {
                            carros += vagas[i][j];
                        }
                        if (carros > maior) {
                            maior = carros;
                            fileiraCheia = i;
                        }
                    }
                    if (maior == 0) {
                        System.out.println("O estacionamento está vazio.");
                    } else {
                        System.out.println("A fileira " + (fileiraCheia + 1) + " tem mais veículos: " + maior);
                    }
                    break;

                case 5:
                    System.out.print("Qual a fileira (1 a 5)? ");
                    int fileira = sc.nextInt();
                    System.out.print("Qual a vaga (1 a 10)? ");
                    int vaga = sc.nextInt();

                    if (fileira < 1 || fileira > 5 || vaga < 1 || vaga > 10) {
                        System.out.println("Essa vaga não existe. Tente novamente.");
                    } else if (vagas[fileira - 1][vaga - 1] == 0) {
                        vagas[fileira - 1][vaga - 1] = 1;
                        System.out.println("Pronto! A vaga agora está ocupada.");
                    } else {
                        vagas[fileira - 1][vaga - 1] = 0;
                        System.out.println("Pronto! A vaga agora está livre.");
                    }
                    break;

                case 0:
                    System.out.println("Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }
}
