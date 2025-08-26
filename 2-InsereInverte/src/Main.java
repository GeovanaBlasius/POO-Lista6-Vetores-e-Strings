import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int [] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("\nNúmeros na ordem inversa:");
        for (int i = 9; i >= 0; i--) {
            System.out.print(numeros[i] + ", ");
        }

        scanner.close();
    }
}
