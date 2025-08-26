import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] data = new int[3];

        System.out.print("Digite uma data (dd/mm/aaaa): ");
        String texto = input.nextLine();
        String[] partes = texto.split("/");

        if (partes.length != 3) {
            System.out.println("Formato inválido! Use dd/mm/aaaa.");
            return;
        }

        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int ano = Integer.parseInt(partes[2]);

        if (dia < 1 || dia > 31) {
            System.out.println("Dia inválido!");
            return;
        }

        if (mes < 1 || mes > 12) {
            System.out.println("Mês inválido!");
            return;
        }

        data[0] = dia;
        data[1] = mes;
        data[2] = ano;

        System.out.println("\nData válida:");
        System.out.println("Dia: " + data[0]);
        System.out.println("Mês: " + data[1]);
        System.out.println("Ano: " + data[2]);

        input.close();
    }
}
