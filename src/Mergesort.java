import java.util.Arrays;

public class Mergesort<T extends Comparable<T>> implements IOrdenador<T> {

    private int comparacoes;
    private int movimentacoes;
    private double tempoOrdenacao;
    private double inicio;

    private double nanoToMilli = 1.0 / 1_000_000;

    @Override
    public int getComparacoes() {
        return comparacoes;
    }

    @Override
    public int getMovimentacoes() {
        return movimentacoes;
    }

    @Override
    public double getTempoOrdenacao() {
        return tempoOrdenacao;
    }

    private void iniciar() {
        this.comparacoes = 0;
        this.movimentacoes = 0;
        this.inicio = System.nanoTime();
    }

    private void terminar() {
        this.tempoOrdenacao = (System.nanoTime() - this.inicio) * nanoToMilli;
    }

    @Override
    public T[] ordenar(T[] dados) {
        T[] dadosOrdenados = Arrays.copyOf(dados, dados.length);
        iniciar();
        if (dadosOrdenados.length > 1) {
            mergeSort(dadosOrdenados, 0, dadosOrdenados.length - 1);
        }
        terminar();
        return dadosOrdenados;
    }

    private void mergeSort(T[] vetor, int esquerda, int direita) {
        if (esquerda < direita) {
            int meio = (esquerda + direita) / 2;
            mergeSort(vetor, esquerda, meio);
            mergeSort(vetor, meio + 1, direita);
            intercalar(vetor, esquerda, meio, direita);
        }
    }

    @SuppressWarnings("unchecked")
    private void intercalar(T[] vetor, int esquerda, int meio, int direita) {
        Comparable<?>[] auxiliar = new Comparable[direita - esquerda + 1];
        int indiceEsquerda = esquerda;
        int indiceDireita = meio + 1;
        int indiceAuxiliar = 0;

        while (indiceEsquerda <= meio && indiceDireita <= direita) {
            comparacoes++;
            if (vetor[indiceEsquerda].compareTo(vetor[indiceDireita]) <= 0) {
                auxiliar[indiceAuxiliar++] = vetor[indiceEsquerda++];
            } else {
                auxiliar[indiceAuxiliar++] = vetor[indiceDireita++];
            }
            movimentacoes++;
        }

        while (indiceEsquerda <= meio) {
            auxiliar[indiceAuxiliar++] = vetor[indiceEsquerda++];
            movimentacoes++;
        }

        while (indiceDireita <= direita) {
            auxiliar[indiceAuxiliar++] = vetor[indiceDireita++];
            movimentacoes++;
        }

        for (int i = 0; i < auxiliar.length; i++) {
            vetor[esquerda + i] = (T) auxiliar[i];
            movimentacoes++;
        }
    }
}