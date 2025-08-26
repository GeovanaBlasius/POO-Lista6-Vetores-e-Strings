import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double notas[][] = new double[10][4];
        double medias[] = new double[10];
        int countAlunosAprovados = 0;

        for (int i = 0; i < notas.length; i++) {
            double soma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print("Informe a nota " + (j + 1) + " do aluno " + (i + 1) + ": ");
                notas[i][j] = input.nextDouble();
                soma += notas[i][j];
            }
            medias[i] = soma / 4;

            if (medias[i] >= 7.0) {
                countAlunosAprovados++;
            }
        }

        System.out.println("\nNúmero de alunos com média maior ou igual a 7.0: " + countAlunosAprovados);

        input.close();
    }
}
