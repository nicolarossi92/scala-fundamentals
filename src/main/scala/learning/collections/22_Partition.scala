package learning.collections

/** Definizione. partition divide gli elementi in due collezioni complementari.
  * Finalità. Produrre entrambi gli esiti dello stesso predicato. Sintassi.
  * Passa un predicato e destruttura la coppia (accettati, scartati).
  */
object Partition:
  // Esempio fondamentale. Passa un predicato e destruttura la coppia (accettati, scartati).
  val (even, odd) = List(1, 2, 3).partition(_ % 2 == 0)

  // Esempi aggiuntivi.
  val (known, unknown) = Vector("", "Ada").partition(_.nonEmpty)

  // Semantica. La prima componente contiene gli elementi per cui il predicato è vero.
  // Confronto con Java. Java offre Collectors.partitioningBy con chiavi booleane.
  // Errori comuni. Invertire i nomi assegnati alle componenti capovolge il significato.
  // Best practice. Usa filter quando serve soltanto la parte accettata.
  // Esercizi
  // 1. Partiziona valori rispetto a una soglia.
  // 2. Verifica l'ordine interno delle due parti.
