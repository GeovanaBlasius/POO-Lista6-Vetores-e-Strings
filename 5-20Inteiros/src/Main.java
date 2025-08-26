import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nPares[] = new int[20];
        int nImpares[] = new int[20];
        int numero;
        int indexPares = 0;
        int indexImpares = 0;

        for (int i = 0; i < 2; i++) {
            System.out.print("Digite um numero: ");
            numero = input.nextInt();

            if (numero % 2 == 0 && indexPares < nPares.length) {
                nPares[indexPares] = numero;
                indexPares++;
            } else if (numero % 2 != 0 && indexImpares < nImpares.length) {
                nImpares[indexImpares] = numero;
                indexImpares++;
            } else {
                System.out.println("Array cheio para esse tipo de número.");
            }
        }
        System.out.print("Pares: ");
        for (int i = 0; i < indexPares; i++) {
            System.out.print(nPares[i] + " ");
        }
        System.out.print("\nÍmpares: ");
        for (int i = 0; i < indexImpares; i++) {
            System.out.print(nImpares[i] + " ");
        }
        input.close();
    }
}
