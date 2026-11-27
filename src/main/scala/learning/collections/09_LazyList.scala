package learning.collections

/** Definizione. LazyList calcola e memorizza gli elementi su richiesta.
  * Finalità. Rappresentare progressioni o sequenze di cui serve solo un
  * prefisso. Sintassi. Usa LazyList.from o #:: e limita il consumo con take.
  */
object LazyListExamples:
  // Esempio fondamentale. Usa LazyList.from o #:: e limita il consumo con take.
  val naturals = LazyList.from(0)

  // Esempi aggiuntivi.
  val squares: LazyList[Int] = naturals.map(n => n * n)
  val prefix = squares.take(4).toList

  // Semantica. Gli elementi forzati sono memorizzati dalla struttura.
  // Confronto con Java. Java Stream può essere pigro ma non è una sequenza memoizzata riusabile.
  // Errori comuni. toList su una LazyList infinita può non terminare.
  // Best practice. Evita di trattenere la testa se scorri grandi sequenze e non ti servono i valori precedenti.
  // Esercizi
  // 1. Prendi i primi cinque dispari.
  // 2. Aggiungi un elemento con #::.
