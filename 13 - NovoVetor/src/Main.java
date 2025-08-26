import java.util.Scanner;

public class Main {
    // Definindo constantes para o tamanho dos vetores
    private static final int TAMANHO_VETOR = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] vetor1 = new int[TAMANHO_VETOR];
        int[] vetor2 = new int[TAMANHO_VETOR];
        int[] vetorIntercalado = new int[TAMANHO_VETOR * 2];

        System.out.println("Digite " + TAMANHO_VETOR + " elementos para o primeiro vetor:");
        for (int i = 0; i < TAMANHO_VETOR; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            vetor1[i] = scanner.nextInt();
        }

        System.out.println("Digite " + TAMANHO_VETOR + " elementos para o segundo vetor:");
        for (int i = 0; i < TAMANHO_VETOR; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            vetor2[i] = scanner.nextInt();
        }

        for (int i = 0; i < TAMANHO_VETOR; i++) {
            vetorIntercalado[i * 2] = vetor1[i];
            vetorIntercalado[i * 2 + 1] = vetor2[i];
        }

        System.out.println("Vetor intercalado:");
        for (int i = 0; i < vetorIntercalado.length; i++) {
            System.out.print(vetorIntercalado[i] + " ");
        }

        scanner.close();
    }
}
