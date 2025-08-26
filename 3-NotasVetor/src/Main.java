import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] numeros = new double[4];
        final int TAM = 4;
        double soma = 0;

        for (int a = 0; a < TAM; a++) {
            System.out.print("Digite a " + (a + 1) + "ª nota: ");
            numeros[a] = input.nextDouble();
            soma += numeros[a];
        }

        System.out.println("\nNotas digitadas:");
        for (int a = 0; a < TAM; a++) {
            System.out.println("Nota " + (a + 1) + ": " + numeros[a]);
        }

        double media = soma / TAM;
        System.out.printf("\nMédia das notas: %.2f\n", media);

        input.close();
    }
}
