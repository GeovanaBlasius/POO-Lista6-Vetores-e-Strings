import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite várias palavras separadas por ponto e vírgula (;): ");
        String linha = input.nextLine();

        String[] palavras = linha.split(";");

        System.out.println("\nPalavras separadas:");
        for (int i = 0; i < palavras.length; i++) {
            System.out.println("Posição " + i + ": " + palavras[i]);
        }
        input.close();
    }
}
