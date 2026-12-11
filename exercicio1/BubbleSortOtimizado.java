import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class BubbleSortOtimizado {

    // Bubble Sort otimizado: para assim que uma passagem nao troca nada
    public static void bubbleSort(int[] v) {
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (v[j] > v[j + 1]) {
                    int aux = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = aux;
                    trocou = true;
                }
            }
            System.out.println("Passagem " + (i + 1) + ": "
                    + Arrays.toString(v));
            if (!trocou) {
                System.out.println("Nenhuma troca nesta passagem: "
                        + "vetor ja ordenado. Encerrando.");
                break;
            }
        }
    }

    // Le uma linha e converte em vetor; linha vazia usa o vetor de exemplo
    static int[] lerVetor(Scanner sc) {
        try {
            String linha = sc.nextLine().trim();
            if (!linha.isEmpty()) {
                String[] partes = linha.split("\\s+");
                int[] v = new int[partes.length];
                for (int k = 0; k < partes.length; k++) {
                    v[k] = Integer.parseInt(partes[k]);
                }
                return v;
            }
        } catch (NoSuchElementException e) {
            // sem entrada: usa o exemplo
        }
        return new int[] {5, 1, 4, 2, 8};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite os numeros separados por espaco "
                + "(Enter = exemplo 5 1 4 2 8):");
        int[] v = lerVetor(sc);
        System.out.println("Vetor original: " + Arrays.toString(v));
        bubbleSort(v);
        System.out.println("Vetor ordenado: " + Arrays.toString(v));
    }
}
