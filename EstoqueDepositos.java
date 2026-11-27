import java.util.Scanner;

public class EstoqueDepositos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] estoque = new int[10][4];

        System.out.println("=== Cadastro de Estoque ===");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nProduto " + (i + 1) + ":");
            for (int j = 0; j < 4; j++) {
                do {
                    System.out.print("Quantidade no depósito " + (j + 1) + ": ");
                    estoque[i][j] = sc.nextInt();
                    if (estoque[i][j] < 0) {
                        System.out.println("Ops, a quantidade não pode ser negativa.");
                    }
                } while (estoque[i][j] < 0);
            }
        }

        int maiorProduto = 0;
        int produtoCampeao = 0;

        System.out.println("\n--- Estoque por produto ---");
        for (int i = 0; i < 10; i++) {
            int totalProduto = 0;
            for (int j = 0; j < 4; j++) {
                totalProduto += estoque[i][j];
            }
            System.out.println("Produto " + (i + 1) + ": " + totalProduto + " unidades");

            if (totalProduto > maiorProduto) {
                maiorProduto = totalProduto;
                produtoCampeao = i;
            }
        }

        int maiorDeposito = 0;
        int depositoCampeao = 0;

        System.out.println("\n--- Estoque por depósito ---");
        for (int j = 0; j < 4; j++) {
            int totalDeposito = 0;
            for (int i = 0; i < 10; i++) {
                totalDeposito += estoque[i][j];
            }
            System.out.println("Depósito " + (j + 1) + ": " + totalDeposito + " unidades");

            if (totalDeposito > maiorDeposito) {
                maiorDeposito = totalDeposito;
                depositoCampeao = j;
            }
        }

        System.out.println("\n--- Resumo ---");
        if (maiorProduto == 0) {
            System.out.println("Os depósitos estão vazios.");
        } else {
            System.out.println("Produto com maior quantidade: Produto " + (produtoCampeao + 1) + " (" + maiorProduto + " unidades)");
            System.out.println("Depósito com maior volume: Depósito " + (depositoCampeao + 1) + " (" + maiorDeposito + " unidades)");
        }
    }
}
