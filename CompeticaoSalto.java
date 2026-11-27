import java.util.Scanner;

public class CompeticaoSalto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[10];
        double[][] saltos = new double[10][3];
        double[] melhores = new double[10];

        System.out.println("=== Competição de Salto ===");

        for (int i = 0; i < 10; i++) {
            System.out.print("\nNome do atleta " + (i + 1) + ": ");
            nomes[i] = sc.nextLine();

            for (int j = 0; j < 3; j++) {
                do {
                    System.out.print("Distância da tentativa " + (j + 1) + " (em metros): ");
                    saltos[i][j] = sc.nextDouble();
                    if (saltos[i][j] < 0) {
                        System.out.println("Ops, a distância não pode ser negativa.");
                    }
                } while (saltos[i][j] < 0);
            }
            sc.nextLine();
        }

        System.out.println("\n--- Desempenho dos atletas ---");
        for (int i = 0; i < 10; i++) {
            double soma = 0;
            for (int j = 0; j < 3; j++) {
                soma += saltos[i][j];
                if (saltos[i][j] > melhores[i]) {
                    melhores[i] = saltos[i][j];
                }
            }
            System.out.printf("%s - Melhor salto: %.2f m | Média: %.2f m%n", nomes[i], melhores[i], soma / 3);
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9 - i; j++) {
                if (melhores[j] < melhores[j + 1]) {
                    double auxSalto = melhores[j];
                    melhores[j] = melhores[j + 1];
                    melhores[j + 1] = auxSalto;

                    String auxNome = nomes[j];
                    nomes[j] = nomes[j + 1];
                    nomes[j + 1] = auxNome;
                }
            }
        }

        System.out.println("\n--- Campeão ---");
        for (int i = 0; i < 10; i++) {
            if (melhores[i] == melhores[0]) {
                System.out.printf("Parabéns, %s! Melhor salto: %.2f m%n", nomes[i], melhores[i]);
            }
        }

        System.out.println("\n--- Ranking ---");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%dº lugar: %s - %.2f m%n", i + 1, nomes[i], melhores[i]);
        }
    }
}
