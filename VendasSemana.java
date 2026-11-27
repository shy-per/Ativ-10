import java.util.Scanner;

public class VendasSemana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] dias = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo"};
        double[][] vendas = new double[7][3];

        System.out.println("=== Controle de Vendas da Semana ===");

        for (int i = 0; i < 7; i++) {
            System.out.println("\n" + dias[i] + ":");
            for (int j = 0; j < 3; j++) {
                do {
                    System.out.print("Quanto vendeu do produto " + (j + 1) + "? R$ ");
                    vendas[i][j] = sc.nextDouble();
                    if (vendas[i][j] < 0) {
                        System.out.println("Ops, o valor não pode ser negativo.");
                    }
                } while (vendas[i][j] < 0);
            }
        }

        double faturamentoSemana = 0;
        double maiorProduto = 0;
        int melhorProduto = 0;

        System.out.println("\n--- Total por produto ---");
        for (int j = 0; j < 3; j++) {
            double totalProduto = 0;
            for (int i = 0; i < 7; i++) {
                totalProduto += vendas[i][j];
            }
            System.out.printf("Produto %d: R$ %.2f%n", j + 1, totalProduto);
            faturamentoSemana += totalProduto;

            if (totalProduto > maiorProduto) {
                maiorProduto = totalProduto;
                melhorProduto = j;
            }
        }

        double maiorDia = 0;
        int melhorDia = 0;

        System.out.println("\n--- Total por dia ---");
        for (int i = 0; i < 7; i++) {
            double totalDia = 0;
            for (int j = 0; j < 3; j++) {
                totalDia += vendas[i][j];
            }
            System.out.printf("%s: R$ %.2f%n", dias[i], totalDia);

            if (totalDia > maiorDia) {
                maiorDia = totalDia;
                melhorDia = i;
            }
        }

        System.out.println("\n--- Resumo ---");
        if (faturamentoSemana == 0) {
            System.out.println("Não houve vendas nesta semana.");
        } else {
            System.out.printf("Produto que mais faturou: Produto %d (R$ %.2f)%n", melhorProduto + 1, maiorProduto);
            System.out.printf("Dia com mais vendas: %s (R$ %.2f)%n", dias[melhorDia], maiorDia);
        }
        System.out.printf("Faturamento total da semana: R$ %.2f%n", faturamentoSemana);
    }
}
