package learning.functions

/** Definizione. Le funzioni sono valori passabili, restituibili e assegnabili.
  * Finalità. Conservare strategie intercambiabili in strutture dati ordinarie.
  * Sintassi. Usa i tipi funzione anche come argomenti di tipi generici.
  */
object FirstClassFunctions {
  // Esempio fondamentale. Usa i tipi funzione anche come argomenti di tipi generici.
  val keep: Int => Int = n => n

  // Esempi aggiuntivi. Conservare strategie intercambiabili in strutture dati ordinarie.
  val actions: Map[String, Int => Int] =
    Map("keep" -> keep, "next" -> ((n: Int) => n + 1))
  def select(name: String): Int => Int = actions.getOrElse(name, keep)

  // Semantica. La selezione restituisce una funzione invocabile in seguito.
  // Confronto con Java. Java può salvare valori con una firma di interfaccia funzionale.
  // Errori comuni. Una mappa di Int salva risultati già valutati.
  // Best practice. Mantieni una firma comune quando memorizzi strategie alternative.
  // Esercizi
  // 1. Aggiungi un'azione.
  // 2. Scegli una funzione con if.
}
