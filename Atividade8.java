public class Atividade8 {
    public static void main(String[] args) {
        // Declara e inicializa o vetor A com 8 elementos
        int[] vetorA = {1, 2, 3, 4, 5, 6, 7, 8};

        // Declara o vetor B com a mesma dimensão de A
        int[] vetorB = new int[vetorA.length];

        // Preenche o vetor B com o triplo dos elementos de A
        for (int i = 0; i < vetorA.length; i++) {
            vetorB[i] = vetorA[i] * 3;
        }

        // Mostra os elementos de B
        System.out.println("Elementos do vetor B (triplo de A):");
        for (int i = 0; i < vetorB.length; i++) {
            System.out.println("  " + vetorB[i]);
        }
    }
}

