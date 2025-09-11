
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Pilha pilha = new Pilha();
        Fila fila = new Fila();
        int opcao;

        System.out.println(". ・ 。. ・ ゜ ✭ ・. ・ ✫ ・ ゜ ・ 。.");
        System.out.println(" Bem-vindo(a) ao programa de Pilha e Fila em Java!");
        System.out.println(". ・ 。. ・ ゜ ✭ ・. ・ ✫ ・ ゜ ・ 。. ");

        do {
            System.out.println(" MENU PRINCIPAL");
            System.out.println("1 Inserir elemento na PILHA");
            System.out.println("2 Remover elemento da PILHA");
            System.out.println("3 Mostrar PILHA");
            System.out.println("4 Inserir elemento na FILA");
            System.out.println("5 Remover elemento da FILA");
            System.out.println("6 Mostrar FILA");
            System.out.println("7 Merge de FILAS (listas encadeadas)");
            System.out.println("8 Merge de VETORES ordenados");
            System.out.println("0 Sair");
            System.out.print("Escolha uma opção: ");
            while (!entrada.hasNextInt()){
                System.out.println("Opção inválida. Selecione uma opção do menu.");
                entrada.next();
            }
            opcao = entrada.nextInt();

            if (opcao == 1) {
                System.out.print("Digite o valor para inserir na pilha: ");
                while (!entrada.hasNextInt()){
                    System.out.println("Por favor, digite um valor válido (Números inteiros).");
                    entrada.next();
                }
                int valor = entrada.nextInt();
                pilha.insere(valor);

            } else if (opcao == 2) {
                pilha.remove();

            } else if (opcao == 3) {
                pilha.imprime();

            } else if (opcao == 4) {
                System.out.print("Digite o valor para inserir na fila: ");
                while (!entrada.hasNextInt()){
                    System.out.println("Por favor, digite um valor válido (Números inteiros).");
                    entrada.next();
                }
                int valor = entrada.nextInt();
                fila.insere(valor);

            } else if (opcao == 5) {
                fila.remove();

            } else if (opcao == 6) {
                fila.imprime();

            } else if (opcao == 7) {
                Fila filaA = new Fila();
                Fila filaB = new Fila();

                // Exemplo fixo do enunciado (filas ordenadas)
                filaA.insere(12);
                filaA.insere(35);
                filaA.insere(52);
                filaA.insere(64);

                filaB.insere(5);
                filaB.insere(15);
                filaB.insere(23);
                filaB.insere(55);
                filaB.insere(75);

                System.out.println("Fila A:");
                filaA.imprime();

                System.out.println("Fila B:");
                filaB.imprime();

                Fila filaC = Merge.mergeFilas(filaA, filaB);

                System.out.println("Resultado do Merge (Fila C):");
                filaC.imprime();

            } else if (opcao == 8) {
                // Exemplo fixo do enunciado (vetores ordenados)
                int[] vetorA = {12, 35, 52, 64};
                int[] vetorB = {5, 15, 23, 55, 75};

                int[] resultado = Merge.mergeVetores(vetorA, 4, vetorB, 5);

                System.out.println("Resultado do Merge de vetores:");
                Merge.imprimeVetor(resultado, 9);

            } else if (opcao == 0) {
                System.out.println("Encerrando o programa. ㋡");
            } else {
                System.out.println("Opção inválida ☹. Digite uma opção válida.");
            }

        } while (opcao != 0);
    }
}
