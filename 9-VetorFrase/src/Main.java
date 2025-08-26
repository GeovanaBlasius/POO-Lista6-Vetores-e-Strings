import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um texto: ");
        String texto = input.nextLine();

        char[] vetor = new char[texto.length()];

        for (int i = 0; i < texto.length(); i++) {
            vetor[i] = texto.charAt(i);
        }

        System.out.println("\nCaracteres no vetor:");
        for (int i = 0; i < vetor.length; i++) {
            System.out.println("Posição " + i + ": " + vetor[i]);
        }
        input.close();
    }
}
