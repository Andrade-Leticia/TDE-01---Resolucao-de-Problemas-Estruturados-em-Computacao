class Merge {

    // Merge de duas FILAS (listas encadeadas ordenadas)
    public static Fila mergeFilas(Fila a, Fila b) {
        Fila c = new Fila();
        Integer valorA = a.remove();
        Integer valorB = b.remove();

        while (valorA != null && valorB != null) {
            if (valorA <= valorB) {
                c.insere(valorA);
                valorA = a.remove();
            } else {
                c.insere(valorB);
                valorB = b.remove();
            }
        }

        while (valorA != null) {
            c.insere(valorA);
            valorA = a.remove();
        }

        while (valorB != null) {
            c.insere(valorB);
            valorB = a.remove();
        }

        return c;
    }

    // Merge de dois VETORES ordenados
    public static int[] mergeVetores(int[] a, int tamanhoA, int[] b, int tamanhoB) {
        int[] c = new int[tamanhoA + tamanhoB];
        int i = 0, j = 0, k = 0;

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

