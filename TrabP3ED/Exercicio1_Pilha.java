// ============================================================
// Exercício 1 – Pilha de inteiros com método localizarCaixa
// ============================================================

public class Exercicio1_Pilha {

    // ── Nó interno da pilha ──────────────────────────────────
    static class No {
        String dado;
        No proximo;

        No(String dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }

    // ── Classe Pilha ─────────────────────────────────────────
    static class Pilha {
        private No topo;

        public Pilha() {
            this.topo = null;
        }

        /** Empilha um código de caixa. */
        public void push(String codigo) {
            No novoNo = new No(codigo);
            novoNo.proximo = topo;
            topo = novoNo;
        }

        /** Desempilha e retorna o código do topo. */
        public String pop() {
            if (isEmpty()) throw new RuntimeException("Pilha vazia!");
            String valor = topo.dado;
            topo = topo.proximo;
            return valor;
        }

        /** Verifica se a pilha está vazia. */
        public boolean isEmpty() {
            return topo == null;
        }

        /**
         * Procura a caixa pelo código informado e retorna sua
         * posição em relação ao topo (topo = posição 1).
         * A pilha NÃO é alterada.
         */
        public String localizarCaixa(String codigo) {
            No atual = topo;
            int posicao = 1;

            while (atual != null) {
                if (atual.dado.equals(codigo)) {
                    return "Caixa encontrada na posição " + posicao + ".";
                }
                atual = atual.proximo;
                posicao++;
            }

            return "Caixa não encontrada.";
        }

        /** Exibe o conteúdo da pilha (do topo à base). */
        public void exibir() {
            No atual = topo;
            System.out.print("Pilha (topo→base): ");
            while (atual != null) {
                System.out.print("[" + atual.dado + "] ");
                atual = atual.proximo;
            }
            System.out.println();
        }
    }

    // ── Testes ───────────────────────────────────────────────
    public static void main(String[] args) {
        Pilha pilha = new Pilha();

        pilha.push("CX001");
        pilha.push("CX002");
        pilha.push("CX003");
        pilha.push("CX004");

        pilha.exibir();

        System.out.println(pilha.localizarCaixa("CX003")); // posição 2
        System.out.println(pilha.localizarCaixa("CX001")); // posição 4
        System.out.println(pilha.localizarCaixa("CX004")); // posição 1
        System.out.println(pilha.localizarCaixa("CX999")); // não encontrada

        // Confirma que a pilha não foi alterada
        pilha.exibir();
    }
}
