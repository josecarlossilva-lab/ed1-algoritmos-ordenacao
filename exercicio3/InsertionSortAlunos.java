public class InsertionSortAlunos {

    // Insertion Sort por nota, da maior para a menor
    public static void insertionSort(Aluno[] alunos) {
        for (int i = 1; i < alunos.length; i++) {
            Aluno chave = alunos[i];
            int j = i - 1;
            // Usar < (e nao <=) nao desloca alunos com nota igual,
            // entao a ordem original deles e mantida (ordenacao estavel)
            while (j >= 0 && alunos[j].getNota() < chave.getNota()) {
                alunos[j + 1] = alunos[j];
                j--;
            }
            alunos[j + 1] = chave;
            System.out.println("i = " + i + " (chave: " + chave.getNome()
                    + "): " + nomes(alunos));
        }
    }

    // Monta "Nome1, Nome2, ..." para acompanhar o teste de mesa
    static String nomes(Aluno[] a) {
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < a.length; k++) {
            if (k > 0) {
                sb.append(", ");
            }
            sb.append(a[k].getNome());
        }
        return sb.toString();
    }

    static void imprimir(Aluno[] alunos) {
        for (Aluno a : alunos) {
            System.out.println("  " + a);
        }
    }

    public static void main(String[] args) {
        Aluno[] turma = {
            new Aluno("Ana", 7.5),
            new Aluno("Bruno", 9.0),
            new Aluno("Carla", 6.0),
            new Aluno("Diego", 9.5),
            new Aluno("Elisa", 8.0)
        };
        System.out.println("Antes da ordenacao:");
        imprimir(turma);
        System.out.println();
        insertionSort(turma);
        System.out.println();
        System.out.println("Depois da ordenacao (nota decrescente):");
        imprimir(turma);
    }
}
