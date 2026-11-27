package learning.typesystem

/** Definizione. Un membro di tipo selezionato su un'istanza può essere distinto
  * da quello di un'altra. Finalità. Impedire di confondere oggetti che
  * appartengono a proprietari diversi. Sintassi. Usa percorso.Tipo per
  * vincolare il tipo al suo proprietario.
  */
object PathDependentTypes:
  // Esempio fondamentale. Usa percorso.Tipo per vincolare il tipo al suo proprietario.
  class Graph:
    class Node(val name: String)
    def label(node: Node): String = node.name

  // Esempi aggiuntivi.
  val first = new Graph
  val second = new Graph
  val node: first.Node = new first.Node("A")
  val name = first.label(node)

  // Semantica. Il compilatore impedisce di consegnare first.Node a second.label, preservando l'appartenenza al grafo.
  // Confronto con Java. Le classi interne Java hanno un riferimento esterno ma il tipo scritto Graph.Node non distingue istanze.
  // Errori comuni. second.label(node) usa il proprietario sbagliato.
  // Best practice. Usa lo stesso percorso stabile nella creazione e nell'uso di valori dipendenti.
  // Esercizi
  // 1. Crea un nodo per second.
  // 2. Scrivi un metodo che accetti un nodo del grafo ricevuto.
