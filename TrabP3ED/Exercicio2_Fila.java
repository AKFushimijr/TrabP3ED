// ============================================================
// Exercício 2 – Fila genérica com método contarPacientes
// ============================================================

public class Exercicio2_Fila {

    // ── Nó genérico ──────────────────────────────────────────
    static class No<T> {
        T dado;
        No<T> proximo;

        No(T dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }

    // ── Classe Fila genérica ─────────────────────────────────
    static class Fila<T> {
        private No<T> inicio;
        private No<T> fim;

        public Fila() {
            this.inicio = null;
            this.fim = null;
        }

        /** Enfileira um elemento no final da fila. */
        public void enqueue(T dado) {
            No<T> novoNo = new No<>(dado);
            if (isEmpty()) {
                inicio = novoNo;
                fim = novoNo;
            } else {
                fim.proximo = novoNo;
                fim = novoNo;
            }
        }

        /** Desenfileira e retorna o elemento do início da fila. */
        public T dequeue() {
            if (isEmpty()) throw new RuntimeException("Fila vazia!");
            T valor = inicio.dado;
            inicio = inicio.proximo;
            if (inicio == null) fim = null;
            return valor;
        }

        /** Verifica se a fila está vazia. */
        public boolean isEmpty() {
            return inicio == null;
        }

        /**
         * Percorre todos os nós da fila e retorna a quantidade
         * de pacientes aguardando atendimento.
         * A estrutura da fila NÃO é alterada.
         */
        public int contarPacientes() {
            int contador = 0;
            No<T> atual = inicio;

            while (atual != null) {
                contador++;
                atual = atual.proximo;
            }

            return contador;
        }

        /** Exibe os elementos da fila (início → fim). */
        public void exibir() {
            No<T> atual = inicio;
            System.out.print("Fila (início→fim): ");
            while (atual != null) {
                System.out.print("[" + atual.dado + "] ");
                atual = atual.proximo;
            }
            System.out.println();
        }
    }

    // ── Testes ───────────────────────────────────────────────
    public static void main(String[] args) {
        Fila<String> fila = new Fila<>();

        fila.enqueue("Ana");
        fila.enqueue("Bruno");
        fila.enqueue("Carlos");
        fila.enqueue("Diana");
        fila.enqueue("Eduardo");

        fila.exibir();

        System.out.println("Total de pacientes: " + fila.contarPacientes()); // 5

        // Atende um paciente e verifica novamente
        System.out.println("Atendendo: " + fila.dequeue());
        System.out.println("Total de pacientes: " + fila.contarPacientes()); // 4

        // Confirma que a fila não foi corrompida
        fila.exibir();

        // Teste com fila vazia
        Fila<String> filaVazia = new Fila<>();
        System.out.println("Fila vazia – total: " + filaVazia.contarPacientes()); // 0
    }
}
