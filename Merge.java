class Merge {

    // Merge de duas FILAS (listas encadeadas ordenadas)
    public static Fila mergeFilas(Fila a, Fila b) {
        Fila c = new Fila();
        NoFila atualA = a.inicio;
        NoFila atualB = b.inicio;

        while (atualA != null && atualB != null) {
            if (atualA.valor <= atualB.valor) {
                c.insere(atualA.valor);
                atualA = atualA.proximo;
            } else {
                c.insere(atualB.valor);
                atualB = atualB.proximo;
            }
        }

        while (atualA != null) {
            c.insere(atualA.valor);
            atualA = atualA.proximo;
        }

        while (atualB != null) {
            c.insere(atualB.valor);
            atualB = atualB.proximo;
        }

        return c;
    }

    // Merge de dois VETORES ordenados
    public static int[] mergeVetores(int[] a, int tamanhoA, int[] b, int tamanhoB) {
        int[] c = new int[tamanhoA + tamanhoB];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < tamanhoA && j < tamanhoB) {
            if (a[i] <= b[j]) {
                c[k] = a[i];
                i = i + 1;
            } else {
                c[k] = b[j];
                j = j + 1;
            }
            k = k + 1;
        }

        while (i < tamanhoA) {
            c[k] = a[i];
            i = i + 1;
            k = k + 1;
        }

        while (j < tamanhoB) {
            c[k] = b[j];
            j = j + 1;
            k = k + 1;
        }

        return c;
    }

    // Imprime o vetor
    public static void imprimeVetor(int[] vetor, int tamanho) {
        int i = 0;
        while (i < tamanho) {
            System.out.print(vetor[i]);
            System.out.print(" ");
            i = i + 1;
        }
        System.out.println();
    }
}

