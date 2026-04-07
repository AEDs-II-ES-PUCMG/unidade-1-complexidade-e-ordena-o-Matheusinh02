import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class App {
    static final int[] tamanhosTesteGrande =  { 31_250_000, 62_500_000, 125_000_000, 250_000_000, 500_000_000 };
    static final int[] tamanhosTesteMedio =   {     12_500,     25_000,      50_000,     100_000,     200_000 };
    static final int[] tamanhosTestePequeno = {          3,          6,          12,          24,          48 };
    static Random aleatorio = new Random();
    static long operacoes;
    static double nanoToMilli = 1.0/1_000_000;

    static void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println("Escolha o metodo de ordenacao:");
        System.out.println("1 - BubbleSort");
        System.out.println("2 - InsertionSort");
        System.out.println("3 - SelectionSort");
        System.out.println("4 - Mergesort");
        System.out.println("0 - Sair");
        System.out.print("Opcao: ");
    }

    static IOrdenador<Integer> criarOrdenador(int opcao) {
        switch (opcao) {
            case 1:
                return new BubbleSort<>();
            case 2:
                return new InsertionSort<>();
            case 3:
                return new SelectionSort<>();
            case 4:
                return new Mergesort<>();
            default:
                return null;
        }
    }

    static String nomeMetodo(int opcao) {
        switch (opcao) {
            case 1:
                return "BubbleSort";
            case 2:
                return "InsertionSort";
            case 3:
                return "SelectionSort";
            case 4:
                return "Mergesort";
            default:
                return "Opcao invalida";
        }
    }
    

    /**
     * Gerador de vetores aleatórios de tamanho pré-definido. 
     * @param tamanho Tamanho do vetor a ser criado.
     * @return Vetor com dados aleatórios, com valores entre 1 e (tamanho/2), desordenado.
     */
    static int[] gerarVetor(int tamanho){
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = aleatorio.nextInt(1, tamanho/2);
        }
        return vetor;        
    }

    /**
     * Gerador de vetores de objetos do tipo Integer aleatórios de tamanho pré-definido. 
     * @param tamanho Tamanho do vetor a ser criado.
     * @return Vetor de Objetos Integer com dados aleatórios, com valores entre 1 e (tamanho/2), desordenado.
     */
    static Integer[] gerarVetorObjetos(int tamanho) {
        Integer[] vetor = new Integer[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = aleatorio.nextInt(1, 10 * tamanho);
        }
        return vetor;
    }


    public static void main(String[] args) {
        int[] tamanhos = tamanhosTestePequeno;

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;

            do {
                exibirMenu();
                opcao = scanner.nextInt();

                if (opcao == 0) {
                    System.out.println("Encerrando o programa.");
                    break;
                }

                IOrdenador<Integer> ordenador = criarOrdenador(opcao);

                if (ordenador == null) {
                    System.out.println("Opcao invalida. Tente novamente.");
                    continue;
                }

                System.out.println("\nMetodo escolhido: " + nomeMetodo(opcao));

                for (int tam : tamanhos) {
                    Integer[] vetorOriginal = gerarVetorObjetos(tam);
                    Integer[] vetorOrdenado = ordenador.ordenar(vetorOriginal);

                    System.out.println("\n========================================");
                    System.out.println("Tamanho do vetor: " + tam);
                    System.out.println("Vetor original: " + Arrays.toString(vetorOriginal));
                    System.out.println("\n" + nomeMetodo(opcao) + ":");
                    System.out.println("Vetor ordenado: " + Arrays.toString(vetorOrdenado));
                    System.out.println("Comparações: " + ordenador.getComparacoes());
                    System.out.println("Movimentações: " + ordenador.getMovimentacoes());
                    System.out.println("Tempo de ordenação (ms): " + ordenador.getTempoOrdenacao());
                }
            } while (true);
        }
    }
}
