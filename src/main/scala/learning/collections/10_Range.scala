package learning.collections

/** Definizione. Range rappresenta una progressione di Int compatta. Finalità.
  * Rappresentare indici o progressioni senza una raccolta materializzata.
  * Sintassi. Scrivi start to end per l'estremo incluso, until per quello
  * escluso e by per il passo.
  */
object RangeExamples:
  // Esempio fondamentale. Scrivi start to end per l'estremo incluso, until per quello escluso e by per il passo.
  val indices = 0 until 5

  // Esempi aggiuntivi.
  val descending = 10 to 0 by -2
  val materialized = descending.toVector

  // Semantica. Gli elementi si determinano aritmeticamente senza una lista di tutti i valori.
  // Confronto con Java. IntStream.range e rangeClosed offrono estremi analoghi.
  // Errori comuni. Un passo zero non è valido.
  // Best practice. Usa until per i limiti superiori esclusivi, tipici degli indici.
  // Esercizi
  // 1. Genera i multipli di tre fino a dodici.
  // 2. Crea una progressione discendente esclusiva.
