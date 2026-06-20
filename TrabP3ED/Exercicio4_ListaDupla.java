// ============================================================
// Exercício 4 – Lista Duplamente Ligada com exibirOrdemInversa
// ============================================================

public class Exercicio4_ListaDupla {

    // ── Nó da lista duplamente ligada ────────────────────────
    static class No {
        String dado;
        No proximo;
        No anterior;

        No(String dado) {
            this.dado = dado;
            this.proximo = null;
            this.anterior = null;
        }
    }

    // ── Lista Duplamente Ligada ───────────────────────────────
    static class ListaDupla {
        private No primeiro;
        private No ultimo; // referências para o primeiro e último nó

        public ListaDupla() {
            this.primeiro = null;
            this.ultimo = null;
        }

        /** Insere uma música no final da playlist. */
        public void inserir(String musica) {
            No novoNo = new No(musica);
            if (primeiro == null) {
                primeiro = novoNo;
                ultimo = novoNo;
                return;
            }
            novoNo.anterior = ultimo;
            ultimo.proximo = novoNo;
            ultimo = novoNo;
        }

        /**
         * Exibe todas as músicas da playlist do final para o início,
         * utilizando os ponteiros anteriores (anterior) da lista.
         * A estrutura da lista NÃO é modificada.
         */
        public void exibirOrdemInversa() {
            if (ultimo == null) {
                System.out.println("Playlist vazia.");
                return;
            }

            System.out.print("Playlist (inversa): ");
            No atual = ultimo;
            while (atual != null) {
                System.out.print("[" + atual.dado + "] ");
                atual = atual.anterior;
            }
            System.out.println();
        }

        /** Exibe as músicas na ordem normal (primeiro → último). */
        public void exibirOrdemNormal() {
            No atual = primeiro;
            System.out.print("Playlist (normal):  ");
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
        ListaDupla playlist = new ListaDupla();

        playlist.inserir("Bohemian Rhapsody");
        playlist.inserir("Stairway to Heaven");
        playlist.inserir("Hotel California");
        playlist.inserir("Smells Like Teen Spirit");
        playlist.inserir("Imagine");

        playlist.exibirOrdemNormal();
        playlist.exibirOrdemInversa();

        // Confirma que a lista não foi modificada após exibirOrdemInversa
        System.out.println("\n-- Verificação: lista intacta após exibição inversa --");
        playlist.exibirOrdemNormal();

        // Teste com lista vazia
        ListaDupla vazia = new ListaDupla();
        vazia.exibirOrdemInversa();
    }
}
