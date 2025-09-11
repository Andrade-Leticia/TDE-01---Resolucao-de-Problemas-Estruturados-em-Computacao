# TDE 01 - Manipulação de Estruturas de Fila e Pilha Dinâmicas

Projeto desenvolvido em Java para a matéria de Resolução de Problemas Estruturados em Computação, do 4° semestre do ano 2025 do curso Bacharelado em Ciência da Computação, 
ministrada pelo professor Andrey Cabral Meira na PUCPR.

Desenvolvido por: Alana da Conceição Queiroz, Brenda Gabrielli Barbosa, Leticia Maria Maia de Andrade Vieira.

O projeto desenvolvido implementa:  

1. **Pilha** usando lista encadeada.  
2. **Fila** usando lista encadeada.  
3. **Merge** de duas filas ordenadas (listas encadeadas e vetores).  
4. **Menu interativo** para o usuário escolher a operação a ser executada.  

---

## Funcionalidades  

- **Pilha (Lista Encadeada)**  
  - `insere(valor)` → Insere elemento no topo da pilha  
  - `remove()` → Remove o elemento do topo  
  - `imprime()` → Lista todos os elementos da pilha  

- **Fila (Lista Encadeada)**  
  - `insere(valor)` → Insere no final da fila  
  - `remove()` → Remove do início  
  - `imprime()` → Lista todos os elementos da fila  

- **Merge de Filas Ordenadas (Lista Encadeada)**  
  Junta duas filas **já ordenadas** em uma terceira também ordenada.  

- **Merge de Vetores Ordenados**  
  Junta dois vetores **já ordenados** em um terceiro também ordenado.  

---
## Estrutura do Projeto

┣ 📜 Main.java → Menu interativo (Pilha, Fila, Merge)

┣ 📜 Pilha.java → Implementação da Pilha com lista encadeada

┣ 📜 Fila.java → Implementação da Fila com lista encadeada

┣ 📜 Merge.java → Funções de merge (listas encadeadas e vetores)

┗ 📜 README.md → Documentação do projeto

---
## PARTES DO CÓDIGO

## Pilha.java  

A classe `Pilha` utiliza nós encadeados (`NoPilha`) e oferece três operações principais:  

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
- Exemplo de uso para o código:
Pilha pilha = new Pilha();

pilha.insere(5);

pilha.insere(10);

pilha.insere(15);

pilha.imprime();

pilha.remove();

pilha.imprime();

## Fila.java

A classe Fila implementa inserção no final, remoção no início e impressão de todos os elementos.

- Exemplo de uso para o código:
Fila fila = new Fila();

fila.insere(10);

fila.insere(20);

fila.insere(30);

fila.imprime();

fila.remove();

fila.imprime();

## Merge.java

Contém dois métodos principais:

* mergeFilas(Fila a, Fila b): Combina duas filas ordenadas em uma nova fila ordenada.
* mergeVetores(int[] a, int tamanhoA, int[] b, int tamanhoB): Faz o mesmo para vetores.

- Exemplo de saída do merge das filas:
Fila A:

Elementos da fila: 12 35 52 64

Fila B:

Elementos da fila: 5 15 23 55 75

Resultado do Merge (Fila C):

Elementos da fila: 5 12 15 23 35 52 55 64 75

- Exemplo de saída do merge dos vetores:
- 
Resultado do Merge de vetores:

5 12 15 23 35 52 55 64 75

## Main.Java

Gerencia um menu interativo para acessar as funcionalidades do programa.

- Exemplo de saída do Main:

 MENU PRINCIPAL

1 Inserir elemento na PILHA

2 Remover elemento da PILHA

3 Mostrar PILHA

4 Inserir elemento na FILA

5 Remover elemento da FILA

6 Mostrar FILA

7 Merge de FILAS (listas encadeadas)

8 Merge de VETORES ordenados

0 Sair

Escolha uma opção:

--
