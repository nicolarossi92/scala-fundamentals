package learning.collections

/** Definizione. Una for comprehension con yield costruisce un risultato dagli
  * elementi visitati. Finalità. Esprimere l'attraversamento con una sintassi
  * comune a più tipi. Sintassi. Scrivi for con un generatore e yield per la
  * trasformazione.
  */
object ForComprehension:
  // Esempio fondamentale. Scrivi for con un generatore e yield per la trasformazione.
  val doubled = for n <- List(1, 2) yield n * 2
  val mapped = List(1, 2).map(n => n * 2)

  // Esempi aggiuntivi.
  def visit(values: List[Int]): Unit =
    for n <- values do println(n)
  def equivalent(values: List[Int]): Unit = values.foreach(n => println(n))

  // Semantica. Con un generatore semplice yield usa map, mentre do usa foreach.
  // Confronto con Java. Un enhanced for Java è orientato agli effetti.
  // Errori comuni. Senza yield non ottieni una nuova sequenza.
  // Best practice. Usa yield quando il chiamante consuma il risultato e do per gli effetti.
  // Esercizi
  // 1. Traduci un for che calcola la lunghezza.
  // 2. Riscrivi foreach usando do.
