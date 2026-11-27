package learning.objectorientation

/** Definizione. Scala può sintetizzare una forma apply per costruire classi
  * concrete senza new. Finalità. Ridurre la sintassi nelle costruzioni
  * ordinarie. Sintassi. Chiama il nome della classe con gli argomenti del
  * costruttore.
  */
object UniversalApply:
  // Esempio fondamentale. Chiama il nome della classe con gli argomenti del costruttore.
  class Lamp(val watts: Int)
  val desk = Lamp(5)

  // Esempi aggiuntivi.
  class Cable(val length: Int):
    def this() = this(1)
  val standard = Cable()

  // Semantica. La forma generata inoltra ai costruttori accessibili in assenza delle condizioni che la sopprimono, come un apply esplicito nel companion.
  // Confronto con Java. Java richiede new o una factory dichiarata.
  // Errori comuni. Omettere new non rende accessibile un costruttore privato.
  // Best practice. Usa new se vuoi rendere esplicita la selezione del costruttore.
  // Esercizi
  // 1. Aggiungi un overload.
  // 2. Confronta con un apply personalizzato.
