import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int TAMANHO_VETOR = 10;
        int[] valores = new int[TAMANHO_VETOR];

        for (int i = 0; i < TAMANHO_VETOR; i++) {
            int valor;
            do {
                System.out.print("Digite um valor entre 0 e 20 para a posição " + (i + 1) + ": ");
                valor = scanner.nextInt();
                if (valor < 0 || valor > 20) {
                    System.out.println("Valor inválido! Por favor, insira um valor entre 0 e 20.");
                }
            } while (valor < 0 || valor > 20);
            valores[i] = valor;
        }

        for (int i = 0; i < TAMANHO_VETOR - 1; i++) {
            for (int j = i + 1; j < TAMANHO_VETOR; j++) {
                if (valores[i] > valores[j]) {
                    int temp = valores[i];
                    valores[i] = valores[j];
                    valores[j] = temp;
                }
            }
        }

        System.out.println("\nGráfico de barras:");
        for (int i = 0; i < TAMANHO_VETOR; i++) {
            System.out.print(valores[i] + ": ");
            for (int j = 0; j < valores[i]; j++) {
                System.out.print("#");
            }
            System.out.println();
        }
        scanner.close();
    }
}
