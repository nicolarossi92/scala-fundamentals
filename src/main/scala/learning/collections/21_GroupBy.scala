package learning.collections

/** Definizione. groupBy classifica ogni elemento sotto una chiave. Finalità.
  * Preparare una mappa di elementi classificati dalla stessa proprietà.
  * Sintassi. Passa una funzione A => K e ottieni una Map di gruppi.
  */
object GroupBy:
  // Esempio fondamentale. Passa una funzione A => K e ottieni una Map di gruppi.
  val groups = List("a", "bb", "cc").groupBy(_.length)

  // Esempi aggiuntivi.
  val parity = Vector(1, 2, 3, 4).groupBy(_ % 2 == 0)
  val evens = parity.getOrElse(true, Vector.empty)

  // Semantica. Ogni elemento appartiene a un gruppo e l'ordine delle chiavi non è un contratto generale.
  // Confronto con Java. Java Collectors.groupingBy svolge un ruolo simile.
  // Errori comuni. Leggere una chiave senza controllare che esista può lanciare.
  // Best practice. Usa groupMapReduce quando serve solo un aggregato per chiave.
  // Esercizi
  // 1. Raggruppa parole per iniziale.
  // 2. Calcola la dimensione di ciascun gruppo.
