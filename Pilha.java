class NoPilha {
    int valor;
    NoPilha proximo;
}

class Pilha {
    NoPilha topo = null;

    void insere(int valor) {
        NoPilha novo = new NoPilha();
        novo.valor = valor;
        novo.proximo = topo;
        topo = novo;
        System.out.println("Valor " + valor + " inserido na pilha!");
    }

    void remove() {
        if (topo != null) {
            System.out.println("Valor removido da pilha: " + topo.valor);
            topo = topo.proximo;
        } else {
            System.out.println("A pilha está vazia. Nada para remover.");
        }
    }

    void imprime() {
        if (topo == null) {
            System.out.println("A pilha está vazia.");
            return;
        }

        System.out.println("Elementos da pilha (do topo para o fundo):");
        NoPilha atual = topo;
        while (atual != null) {
            System.out.println("☆ " + atual.valor);
            atual = atual.proximo;
        }
    }
}
