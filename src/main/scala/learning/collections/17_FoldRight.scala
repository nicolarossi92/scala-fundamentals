package learning.collections

/** Definizione. foldRight combina gli elementi a partire dal lato destro.
  * Finalità. Calcolare un risultato con ordine di raggruppamento da destra.
  * Sintassi. Usa foldRight(iniziale)((elemento, accumulatore) => risultato).
  */
object FoldRight:
  // Esempio fondamentale. Usa foldRight(iniziale)((elemento, accumulatore) => risultato).
  val result = List(1, 2, 3).foldRight(0)(_ - _)

  // Esempi aggiuntivi.
  val sameOrder =
    List(1, 2).foldRight(List.empty[String])((n, tail) => n.toString :: tail)

  // Semantica. Il raggruppamento è a destra e il parametro accumulatore è il secondo.
  // Confronto con Java. Java Stream non espone un foldRight generale.
  // Errori comuni. Scambiare gli argomenti cambia sottrazione e altre operazioni non commutative.
  // Best practice. Rendi evidente l'ordine se il passo non è associativo.
  // Esercizi
  // 1. Espandi a mano la sottrazione.
  // 2. Costruisci una Lista di coppie.
