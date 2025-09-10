class Node {
    int valor;
    Node proximo;

    Node(int valor) {
        this.valor = valor;
        this.proximo = null;
    }
}

class Fila {
    private Node comeco; // inicio fila
    private Node fim; // fim fila

    public Fila() {
        this.comeco = null;
        this.fim = null;
    }

    // Inserir no final
    public void insere(int valor) {
        Node novo = new Node(valor);
        if (fim == null) { // fila vazia
            comeco = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
    }

    // Remover do início
    public Integer remove() {
        if (comeco == null) {
            System.out.println("Fila vazia! Nada para remover.");
            return null;
        }
        int removido =  comeco.valor;
        comeco = comeco.proximo;
        if (comeco == null) { // fila ficou vazia
            fim = null;
        }
        return removido;
    }

    // Imprimir todos os elementos
    public void imprime() {
        if (comeco == null) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.print("Elementos da fila: ");
        Node atual = comeco;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}