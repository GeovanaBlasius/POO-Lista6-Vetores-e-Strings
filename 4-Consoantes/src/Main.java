import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[] letras = new char[10];
        int consoantes = 0;
        final int TAM = 10;

        System.out.println("Digite 10 letras (uma por vez):");
        for (int i = 0; i < TAM; i++) {
            System.out.print("Letra " + (i + 1) + ": ");
            letras[i] = input.next().toLowerCase().charAt(0);
        }
        System.out.println("\nConsoantes digitadas:");
        for (int i = 0; i < TAM; i++) {
            char c = letras[i];

            if (Character.isLetter(c) && !"aeiou".contains(String.valueOf(c))) {
                System.out.print(c + " ");
                consoantes++;
            }
        }
        System.out.println("\n\nTotal de consoantes: " + consoantes);
        input.close();
    }
}
