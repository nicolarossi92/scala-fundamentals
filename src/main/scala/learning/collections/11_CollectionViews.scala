package learning.collections

/** Definizione. Una view rinvia trasformazioni fino all'attraversamento.
  * Finalità. Evitare risultati intermedi quando una pipeline usa soltanto pochi
  * elementi. Sintassi. Chiama .view e materializza con .toList o .toVector.
  */
object CollectionViews:
  // Esempio fondamentale. Chiama .view e materializza con .toList o .toVector.
  val doubled = List(1, 2, 3).view.map(_ * 2)

  // Esempi aggiuntivi.
  val firstLarge = doubled.filter(_ > 2).take(1).toList

  // Semantica. In genere gli attraversamenti ricalcolano le trasformazioni, a differenza di LazyList.
  // Confronto con Java. Una pipeline Java Stream rinvia operazioni intermedie, ma è normalmente monouso.
  // Errori comuni. Aspettarsi la memoizzazione di una view può raddoppiare il lavoro.
  // Best practice. Materializza una volta quando devi riusare spesso il risultato.
  // Esercizi
  // 1. Materializza due volte la stessa view.
  // 2. Confronta map eager e map su view.
