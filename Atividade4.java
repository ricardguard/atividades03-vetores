import java.util.Scanner;

public class Atividade4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[3];
        int soma = 0;

        System.out.println("Digite 3 números:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
            soma += numeros[i];
        }

        double media = (double) soma / numeros.length;

        System.out.println("Números inseridos: ");
        for (int i = 0; i < 3; i++) {
            System.out.println("  " + numeros[i]);
        }
        System.out.println("A média dos números é: " + media);

        scanner.close();
    }
}

