public class Atividade3 {
    public static void main(String[] args) {
        // Declara e inicializa o vetor com 2 posições
        int[] vetor = {5, 10};

        System.out.println("Vetor antes da troca: " + vetor[0] + ", " + vetor[1]);

        // Troca os valores entre as posições
        int temp = vetor[0];
        vetor[0] = vetor[1];
        vetor[1] = temp;

        System.out.println("Vetor depois da troca: " + vetor[0] + ", " + vetor[1]);
    }
}

