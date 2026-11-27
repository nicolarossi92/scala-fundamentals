package learning.collections

/** Definizione. scanLeft restituisce gli stati intermedi di un accumulo.
  * Finalità. Conservare il percorso dell'accumulatore per ispezionarlo o
  * riutilizzarlo. Sintassi. Usa scanLeft(seme)(passo) per includere il seme e
  * ciascun nuovo stato.
  */
object Scan:
  // Esempio fondamentale. Usa scanLeft(seme)(passo) per includere il seme e ciascun nuovo stato.
  val balances = List(2, -1, 3).scanLeft(0)(_ + _)

  // Esempi aggiuntivi.
  val suffixSums = List(1, 2, 3).scanRight(0)(_ + _)

  // Semantica. Il risultato ha un elemento in più rispetto all'ingresso.
  // Confronto con Java. Java Stream non espone una scansione prefissa generale.
  // Errori comuni. Il primo risultato di scanLeft è il seme stesso.
  // Best practice. Usa foldLeft quando serve soltanto lo stato finale.
  // Esercizi
  // 1. Modella un saldo iniziale diverso da zero.
  // 2. Costruisci prodotti prefissi.
