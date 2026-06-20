// ============================================================
// Exercício 3 – Lista Simplesmente Ligada com removerUltimo
// ============================================================

public class Exercicio3_ListaSimples {

    // ── Nó da lista ──────────────────────────────────────────
    static class No {
        String dado;
        No proximo;

        No(String dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }

    // ── Lista Simplesmente Ligada ─────────────────────────────
    static class ListaSimples {
        private No primeiro; // única referência disponível

        public ListaSimples() {
            this.primeiro = null;
        }

        /** Insere um título de livro no final da lista. */
        public void inserir(String titulo) {
            No novoNo = new No(titulo);
            if (primeiro == null) {
                primeiro = novoNo;
                return;
            }
            No atual = primeiro;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novoNo;
        }

        /**
         * Remove o último nó da lista.
         * Retorna o título do livro removido ou
         * "biblioteca vazia" se a lista estiver vazia.
         */
        public String removerUltimo() {
            // Lista vazia
            if (primeiro == null) {
                return "biblioteca vazia";
            }

            // Único elemento
            if (primeiro.proximo == null) {
                String titulo = primeiro.dado;
                primeiro = null;
                return titulo;
            }

            // Percorre até o penúltimo nó
            No atual = primeiro;
            while (atual.proximo.proximo != null) {
                atual = atual.proximo;
            }

            // actual agora é o penúltimo; seu próximo é o último
            String titulo = atual.proximo.dado;
            atual.proximo = null;
            return titulo;
        }

        /** Verifica se a lista está vazia. */
        public boolean isEmpty() {
            return primeiro == null;
        }

        /** Exibe os títulos cadastrados. */
        public void exibir() {
            No atual = primeiro;
            System.out.print("Biblioteca: ");
            if (atual == null) {
                System.out.println("[vazia]");
                return;
            }
            while (atual != null) {
                System.out.print("[" + atual.dado + "] ");
                atual = atual.proximo;
            }
            System.out.println();
        }
    }

    // ── Testes ───────────────────────────────────────────────
    public static void main(String[] args) {
        ListaSimples biblioteca = new ListaSimples();

        biblioteca.inserir("Dom Quixote");
        biblioteca.inserir("O Senhor dos Anéis");
        biblioteca.inserir("Harry Potter");
        biblioteca.inserir("1984");

        biblioteca.exibir();

        System.out.println("Removido: " + biblioteca.removerUltimo()); // 1984
        biblioteca.exibir();

        System.out.println("Removido: " + biblioteca.removerUltimo()); // Harry Potter
        biblioteca.exibir();

        System.out.println("Removido: " + biblioteca.removerUltimo()); // O Senhor dos Anéis
        System.out.println("Removido: " + biblioteca.removerUltimo()); // Dom Quixote
        biblioteca.exibir();

        // Teste com lista vazia
        System.out.println("Removido: " + biblioteca.removerUltimo()); // biblioteca vazia
    }
}
