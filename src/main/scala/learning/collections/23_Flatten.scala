package learning.collections

/** Definizione. flatten rimuove un livello di raccolte annidate. Finalità.
  * Riunire il contenuto di strutture annidate a un unico livello. Sintassi.
  * Invoca .flatten su una raccolta di elementi convertibili in raccolte
  * attraversabili.
  */
object Flatten:
  // Esempio fondamentale. Invoca .flatten su una raccolta di elementi convertibili in raccolte attraversabili.
  val flat = List(List(1), List(2, 3)).flatten

  // Esempi aggiuntivi.
  val present = List(Some(2), None, Some(3)).flatten

  // Semantica. In queste sequenze il risultato concatena gli elementi in ordine, saltando i contenitori vuoti.
  // Confronto con Java. Java usa flatMap con una conversione a Stream.
  // Errori comuni. Una struttura a tre livelli richiede due flatten per arrivare alle foglie.
  // Best practice. Usa flatMap se devi trasformare i dati prima di concatenarli.
  // Esercizi
  // 1. Appiattisci una lista di Vector.
  // 2. Rimuovi un livello da una lista tripla.
