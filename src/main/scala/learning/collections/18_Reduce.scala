package learning.collections

/** Definizione. reduce combina elementi senza un seme fornito dal chiamante.
  * Finalità. Aggregare un insieme di risultati senza inventare un valore
  * neutro. Sintassi. Usa reduce o reduceOption per gestire una raccolta
  * potenzialmente vuota.
  */
object Reduce:
  // Esempio fondamentale. Usa reduce o reduceOption per gestire una raccolta potenzialmente vuota.
  val highest = List(2, 5, 1).reduce(_ max _)

  // Esempi aggiuntivi.
  val optional = List.empty[Int].reduceOption(_ + _)

  // Semantica. Su un input vuoto reduce lancia, mentre reduceOption restituisce None.
  // Confronto con Java. Java Stream.reduce senza identità restituisce Optional.
  // Errori comuni. Usare reduce su una lista filtrata può incontrare l'input vuoto.
  // Best practice. Usa reduceOption se non puoi garantire che l'input contenga elementi.
  // Esercizi
  // 1. Calcola il minimo opzionale.
  // 2. Confronta reduceOption e foldLeft con uno zero.
