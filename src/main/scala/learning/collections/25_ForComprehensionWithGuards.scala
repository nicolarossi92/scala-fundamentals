package learning.collections

/** Definizione. Una guardia filtra gli elementi ammessi a una comprehension.
  * Finalità. Omettere i valori fuori criterio prima della trasformazione.
  * Sintassi. Dopo il generatore scrivi if predicato.
  */
object ForComprehensionWithGuards:
  // Esempio fondamentale. Dopo il generatore scrivi if predicato.
  val doubled = for n <- List(1, 2, 3) if n > 1 yield n * 2
  val mapped = List(1, 2, 3).withFilter(_ > 1).map(_ * 2)

  // Esempi aggiuntivi.
  def visit(values: List[Int]): Unit =
    for n <- values if n > 1 do println(n)
  def equivalent(values: List[Int]): Unit =
    values.withFilter(_ > 1).foreach(println)

  // Semantica. Il compilatore inserisce withFilter prima del metodo terminale; con List non si crea una lista filtrata intermedia.
  // Confronto con Java. Java combina if nel loop o Stream.filter in una pipeline.
  // Errori comuni. Il tipo del generatore deve offrire withFilter compatibile.
  // Best practice. Se il fallimento della condizione deve produrre un errore, modella l'errore esplicitamente.
  // Esercizi
  // 1. Usa due guardie.
  // 2. Traduci una guardia su stringhe.
