import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final int TOTAL_ALUNOS = 30;
        int[] idades = new int[TOTAL_ALUNOS];
        double[] alturas = new double[TOTAL_ALUNOS];

        Scanner input = new Scanner(System.in);
        double somaAlturas = 0;

        for (int i = 0; i < TOTAL_ALUNOS; i++) {
            System.out.print("Digite a idade do aluno " + (i + 1) + ": ");
            idades[i] = input.nextInt();

            System.out.print("Digite a altura do aluno " + (i + 1) + " (ex: 1.60): ");
            alturas[i] = input.nextDouble();

            somaAlturas += alturas[i];
        }
        double mediaAltura = somaAlturas / TOTAL_ALUNOS;
        int contador = 0;

        for (int i = 0; i < TOTAL_ALUNOS; i++) {
            if (idades[i] > 13 && alturas[i] < mediaAltura) {
                contador++;
            }
        }
        System.out.printf("\nMédia de altura: %.2f metros\n", mediaAltura);
        System.out.println("Número de alunos com mais de 13 anos e altura abaixo da média: " + contador);

        input.close();
    }
}
