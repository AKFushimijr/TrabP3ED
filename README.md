Implementação dos quatro exercícios da lista utilizando as principais estruturas de dados lineares: Pilha, Fila Genérica, Lista Simplesmente Ligada e Lista Duplamente Ligada.


📁 Estrutura dos arquivos

.
├── Exercicio1_Pilha.java          # Pilha de Strings com localizarCaixa()
├── Exercicio2_Fila.java           # Fila genérica com contarPacientes()
├── Exercicio3_ListaSimples.java   # Lista Simplesmente Ligada com removerUltimo()
├── Exercicio4_ListaDupla.java     # Lista Duplamente Ligada com exibirOrdemInversa()
└── README.md


▶️ Como compilar e executar

Cada arquivo é independente e possui seu próprio main com casos de teste.

bash# Compilar
javac Exercicio1_Pilha.java
javac Exercicio2_Fila.java
javac Exercicio3_ListaSimples.java
javac Exercicio4_ListaDupla.java

# Executar
java Exercicio1_Pilha
java Exercicio2_Fila
java Exercicio3_ListaSimples
java Exercicio4_ListaDupla


Requisito: JDK 8 ou superior.




📝 Exercícios

Exercício 1 — Pilha: localizarCaixa(String codigo)

Contexto: empresa de logística controla caixas em um caminhão usando uma Pilha (LIFO).

Método implementado:

javapublic String localizarCaixa(String codigo)

Funcionamento:


Percorre os nós com um ponteiro auxiliar a partir do topo, sem remover elementos.
Incrementa um contador de posição a cada nó visitado (topo = posição 1).
Retorna "Caixa encontrada na posição N." ou "Caixa não encontrada.".


Saída esperada:

Pilha (topo→base): [CX004] [CX003] [CX002] [CX001]
Caixa encontrada na posição 2.
Caixa encontrada na posição 4.
Caixa encontrada na posição 1.
Caixa não encontrada.


Exercício 2 — Fila Genérica: contarPacientes()

Contexto: clínica médica registra pacientes em uma fila de atendimento.

Método implementado:

javapublic int contarPacientes()

Funcionamento:


Percorre todos os nós da fila a partir de inicio usando ponteiro auxiliar.
Conta cada nó sem remover ou alterar a estrutura.
Retorna o total de pacientes aguardando.


Saída esperada:

Fila (início→fim): [Ana] [Bruno] [Carlos] [Diana] [Eduardo]
Total de pacientes: 5
Atendendo: Ana
Total de pacientes: 4
Fila vazia – total: 0


Exercício 3 — Lista Simplesmente Ligada: removerUltimo()

Contexto: biblioteca armazena títulos de livros em uma lista simplesmente ligada.

Método implementado:

javapublic String removerUltimo()

Funcionamento:

Trata três casos distintos:

SituaçãoComportamentoLista vaziaRetorna "biblioteca vazia"Único elementoRemove primeiro e retorna o títuloCaso geralPercorre até o penúltimo nó e seta proximo = null

Saída esperada:

Biblioteca: [Dom Quixote] [O Senhor dos Anéis] [Harry Potter] [1984]
Removido: 1984
Removido: Harry Potter
Removido: O Senhor dos Anéis
Removido: Dom Quixote
Removido: biblioteca vazia


Exercício 4 — Lista Duplamente Ligada: exibirOrdemInversa()

Contexto: plataforma de música armazena uma playlist em uma lista duplamente ligada.

Método implementado:

javapublic void exibirOrdemInversa()

Funcionamento:


Parte do nó ultimo e navega pelos ponteiros anterior até chegar ao início.
Exibe cada música sem remover ou alterar qualquer nó.
Se a lista estiver vazia, exibe "Playlist vazia.".


Saída esperada:

Playlist (normal):  [Bohemian Rhapsody] [Stairway to Heaven] [Hotel California] [Smells Like Teen Spirit] [Imagine]
Playlist (inversa): [Imagine] [Smells Like Teen Spirit] [Hotel California] [Stairway to Heaven] [Bohemian Rhapsody]


🧠 Conceitos aplicados

EstruturaPolítica de acessoReferências mantidasPilhaLIFO — Last In, First OuttopoFila Genérica <T>FIFO — First In, First Outinicio e fimLista Simplesmente LigadaSequencial por proximoprimeiroLista Duplamente LigadaBidirecional proximo/anteriorprimeiro e ultimo
