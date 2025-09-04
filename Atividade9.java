import java.util.Scanner;

public class Atividade9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] modelosCarros = new String[5];
        double[] consumoCarros = new double[5];

        System.out.println("Cadastro de carros e consumo:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Modelo do carro " + (i + 1) + ": ");
            modelosCarros[i] = scanner.nextLine();
            System.out.print("Consumo (km/l) do " + modelosCarros[i] + ": ");
            consumoCarros[i] = scanner.nextDouble();
            scanner.nextLine(); // Consumir a quebra de linha pendente
        }

        // a) O modelo do carro mais econômico.
        int indiceMaisEconomico = 0;
        for (int i = 1; i < 5; i++) {
            if (consumoCarros[i] > consumoCarros[indiceMaisEconomico]) {
                indiceMaisEconomico = i;
            }
        }
        System.out.println("\nO carro mais econômico é: " + modelosCarros[indiceMaisEconomico]);

        // b) Quantos litros de combustível cada um dos carros cadastrados consome para percorrer uma distância de 1000 quilômetros.
        System.out.println("\nConsumo para percorrer 1000 km:");
        for (int i = 0; i < 5; i++) {
            double litrosNecessarios = 1000.0 / consumoCarros[i];
            System.out.printf("%s: %.2f litros\n", modelosCarros[i], litrosNecessarios);
        }

        scanner.close();
    }
}

