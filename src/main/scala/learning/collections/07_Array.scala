package learning.collections

/** Definizione. Array è una struttura JVM mutabile a lunghezza fissa. Finalità.
  * Usare memoria indicizzata compatibile con le API JVM. Sintassi. Usa
  * Array(...) e assegna con array(indice) = valore.
  */
object ArrayExamples:
  // Esempio fondamentale. Usa Array(...) e assegna con array(indice) = valore.
  val sample = Array(1, 2)

  // Esempi aggiuntivi.
  def changedCopy(values: Array[Int]): Array[Int] =
    val copy = values.clone()
    if copy.nonEmpty then copy(0) = 42
    copy

  // Semantica. L'assegnazione aggiorna la cella dell'array senza creare una nuova raccolta.
  // Confronto con Java. Corrisponde agli array JVM con sintassi di accesso a parentesi.
  // Errori comuni. Gli indici validi partono da zero e terminano prima di length.
  // Best practice. Clona un array prima di consegnarlo se devi proteggere una copia interna mutabile.
  // Esercizi
  // 1. Clona un array di stringhe.
  // 2. Verifica come due alias vedono una modifica.
