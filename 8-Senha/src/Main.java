import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        char[] vogais = {'a', 'e', 'i', 'o', 'u'};
        char[] consoantes = {
                'b', 'c', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'm',
                'n', 'p', 'q', 'r', 's', 't', 'v', 'w', 'x', 'y', 'z'
        };
        System.out.print("Digite o tamanho da senha (menor que 26): ");
        int tamanho = input.nextInt();

        if (tamanho <= 0 || tamanho >= 26) {
            System.out.println("Tamanho inválido! Deve ser maior que 0 e menor que 26.");
            return;
        }
        String senha = " ";

        for (int i = 0; i < tamanho; i++) {
            if (i % 2 == 0) {
                int posicao = random.nextInt(consoantes.length);
                senha += consoantes[posicao];
            } else {
                int posicao = random.nextInt(vogais.length);
                senha += vogais[posicao];
            }
        }
        System.out.println("Senha gerada: " + senha);
        input.close();
    }
}
