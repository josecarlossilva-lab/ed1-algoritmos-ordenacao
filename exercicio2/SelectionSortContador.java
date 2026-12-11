import java.util.Arrays;
import java.util.Random;

public class SelectionSortContador {

    static long comparacoes;
    static long trocas;
    static boolean exibirPassagens = true;

    // Selection Sort crescente, contando comparacoes e trocas
    public static void selectionSort(int[] v) {
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < n; j++) {
                comparacoes++;
                if (v[j] < v[indiceMenor]) {
                    indiceMenor = j;
                }
            }
            if (indiceMenor != i) {
                int aux = v[i];
                v[i] = v[indiceMenor];
                v[indiceMenor] = aux;
                trocas++;
            }
            if (exibirPassagens) {
                System.out.println("Passagem " + (i + 1) + ": "
                        + Arrays.toString(v));
            }
        }
    }

    static void zerarContadores() {
        comparacoes = 0;
        trocas = 0;
    }

    // Ordena vetores de varios tamanhos e imprime a tabela de contagens
    static void demonstrar(String titulo, boolean inverso) {
        int[] tamanhos = {10, 100, 1000, 10000};
        Random rnd = new Random(42);
        System.out.println(titulo);
        System.out.printf("%8s %14s %10s %12s%n",
                "n", "comparacoes", "trocas", "limite n-1");
        for (int t : tamanhos) {
            int[] v = new int[t];
            for (int k = 0; k < t; k++) {
                v[k] = inverso ? t - k : rnd.nextInt(100000);
            }
            zerarContadores();
            selectionSort(v);
            System.out.printf("%8d %14d %10d %12d%n",
                    t, comparacoes, trocas, t - 1);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] v = {64, 25, 12, 22, 11};
        int n = v.length;
        System.out.println("Vetor original: " + Arrays.toString(v));
        zerarContadores();
        selectionSort(v);
        System.out.println("Vetor ordenado: " + Arrays.toString(v));
        System.out.println("Tamanho n = " + n);
        long teorico = (long) n * (n - 1) / 2;
        System.out.println("Comparacoes realizadas: " + comparacoes
                + " (teorico: n(n-1)/2 = " + teorico + ")");
        System.out.println("Trocas realizadas: " + trocas
                + " (limite maximo: n-1 = " + (n - 1) + ")");
        System.out.println();

        exibirPassagens = false;
        demonstrar("Vetores aleatorios:", false);
        demonstrar("Vetores em ordem inversa (pior caso):", true);
    }
}
