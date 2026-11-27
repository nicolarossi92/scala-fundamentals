package learning.collections

/** Definizione. filter conserva gli elementi che soddisfano un predicato.
  * Finalità. Restringere una raccolta conservando i valori originali. Sintassi.
  * Chiama filter con una funzione A => Boolean.
  */
object FilterOperation:
  // Esempio fondamentale. Chiama filter con una funzione A => Boolean.
  val even = List(1, 2, 3, 4).filter(_ % 2 == 0)

  // Esempi aggiuntivi.
  val labels = Vector("  ", " a ", "bb").map(_.trim).filter(_.nonEmpty)

  // Semantica. Su sequenze mantiene l'ordine e non trasforma gli elementi trattenuti.
  // Confronto con Java. Java Stream.filter usa Predicate.
  // Errori comuni. Restituire Int invece di Boolean non soddisfa la firma.
  // Best practice. Usa un predicato puro per mantenere l'operazione prevedibile.
  // Esercizi
  // 1. Conserva parole di due caratteri.
  // 2. Inverti il predicato con filterNot.
