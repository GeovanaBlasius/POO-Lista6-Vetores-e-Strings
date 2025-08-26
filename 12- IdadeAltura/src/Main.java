import java.util.Scanner;

public class Main {
    static final int TOTAL_PESSOAS = 5;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] idades = new int[TOTAL_PESSOAS];
        double[] alturas = new double[TOTAL_PESSOAS];

        int somaIdades = 0;
        double somaAlturas = 0;

        int maisNovo = Integer.MAX_VALUE;
        int maisVelho = Integer.MIN_VALUE;
        double maisBaixo = Double.MAX_VALUE;
        double maisAlto = Double.MIN_VALUE;

        int indiceNovo = 0, indiceVelho = 0, indiceBaixo = 0, indiceAlto = 0;

        for (int i = 0; i < TOTAL_PESSOAS; i++) {
            int idade = -1;
            while (idade <= 0) {
                System.out.print("Digite a idade da pessoa " + (i + 1) + ": ");
                if (input.hasNextInt()) {
                    idade = input.nextInt();
                    if (idade <= 0) {
                        System.out.println("Idade deve ser maior que zero.");
                    }
                } else {
                    System.out.println("Valor inválido! Digite um número inteiro.");
                    input.next();
                }
            }
            idades[i] = idade;
            somaIdades += idade;

            double altura = -1;
            while (altura <= 0) {
                System.out.print("Digite a altura da pessoa " + (i + 1) + " (ex: 1.75): ");
                if (input.hasNextDouble()) {
                    altura = input.nextDouble();
                    if (altura <= 0) {
                        System.out.println("Altura deve ser maior que zero.");
                    }
                } else {
                    System.out.println("Valor inválido! Digite um número decimal.");
                    input.next();
                }
            }
            alturas[i] = altura;
            somaAlturas += altura;

            if (idade < maisNovo) {
                maisNovo = idade;
                indiceNovo = i;
            }
            if (idade > maisVelho) {
                maisVelho = idade;
                indiceVelho = i;
            }
            if (altura < maisBaixo) {
                maisBaixo = altura;
                indiceBaixo = i;
            }
            if (altura > maisAlto) {
                maisAlto = altura;
                indiceAlto = i;
            }
        }

        double mediaIdade = (double) somaIdades / TOTAL_PESSOAS;
        double mediaAltura = somaAlturas / TOTAL_PESSOAS;

        System.out.println("\nIdades e alturas na ordem inversa:");
        for (int i = TOTAL_PESSOAS - 1; i >= 0; i--) {
            System.out.println("Pessoa " + (i + 1) + " - Idade: " + idades[i] + ", Altura: " + alturas[i]);
        }
        System.out.println("\nMais novo: Idade " + idades[indiceNovo] + ", Altura: " + alturas[indiceNovo]);
        System.out.println("Mais velho: Idade " + idades[indiceVelho] + ", Altura: " + alturas[indiceVelho]);
        System.out.println("Mais baixo: Altura " + alturas[indiceBaixo] + ", Idade: " + idades[indiceBaixo]);
        System.out.println("Mais alto: Altura " + alturas[indiceAlto] + ", Idade: " + idades[indiceAlto]);

        System.out.printf("\nMédia de idade: %.2f anos\n", mediaIdade);
        System.out.printf("Média de altura: %.2f m\n", mediaAltura);

        System.out.println("\nPessoas com idade abaixo da média:");
        for (int i = 0; i < TOTAL_PESSOAS; i++) {
            if (idades[i] < mediaIdade) {
                System.out.println("Pessoa " + (i + 1) + " - Idade: " + idades[i]);
            }
        }

        System.out.println("\nPessoas com idade acima da média:");
        for (int i = 0; i < TOTAL_PESSOAS; i++) {
            if (idades[i] > mediaIdade) {
                System.out.println("Pessoa " + (i + 1) + " - Idade: " + idades[i]);
            }
        }

        System.out.println("\nPessoas com altura abaixo da média:");
        for (int i = 0; i < TOTAL_PESSOAS; i++) {
            if (alturas[i] < mediaAltura) {
                System.out.println("Pessoa " + (i + 1) + " - Altura: " + alturas[i]);
            }
        }
        System.out.println("\nPessoas com altura acima da média:");
        for (int i = 0; i < TOTAL_PESSOAS; i++) {
            if (alturas[i] > mediaAltura) {
                System.out.println("Pessoa " + (i + 1) + " - Altura: " + alturas[i]);
            }
        }
        input.close();
    }
}
