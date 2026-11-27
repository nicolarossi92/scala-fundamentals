package learning.fundamentals

/** Definizione. Unit ha il solo valore () e rappresenta assenza di un risultato
  * informativo. Finalità. Dichiarare metodi chiamati per i loro effetti.
  * Sintassi. Annota il ritorno : Unit oppure usa () come espressione.
  */
object Unit {
  // Esempio fondamentale. Annota il ritorno : Unit oppure usa () come espressione.
  val noResult: Unit = ()

  // Esempi aggiuntivi. Dichiarare metodi chiamati per i loro effetti.
  def record(message: String): Unit =
    println(message) // L'effetto è la stampa.

  // Semantica. Nel contesto Unit Scala può scartare il risultato di un'espressione di altro tipo.
  // Confronto con Java. void è l'analogo per i metodi Java, ma Unit è un tipo utilizzabile anche nei generici.
  // Errori comuni. L'annotazione Unit può nascondere un valore calcolato che il chiamante si aspettava di ricevere.
  // Best practice. Usa Unit quando l'effetto è intenzionale.
  // Esercizi
  // 1. Scrivi un metodo che stampi due messaggi.
  // 2. Dichiara una lista di valori Unit.
}
