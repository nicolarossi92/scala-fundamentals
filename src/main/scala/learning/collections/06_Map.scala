package learning.collections

/** Definizione. Map associa chiavi uniche a valori. Finalità. Cercare e
  * aggiornare dati mediante una chiave. Sintassi. Scrivi Map(chiave -> valore)
  * e usa get per un risultato opzionale.
  */
object MapExamples:
  // Esempio fondamentale. Scrivi Map(chiave -> valore) e usa get per un risultato opzionale.
  val counts = Map("a" -> 2, "b" -> 4)
  val count = counts.get("a")

  // Esempi aggiuntivi.
  val changed = counts.updated("a", 3)
  val absent = changed.getOrElse("c", 0)

  // Semantica. updated produce una nuova mappa immutabile.
  // Confronto con Java. Map.get in Java restituisce spesso null per chiave assente.
  // Errori comuni. counts("c") lancia per una chiave mancante.
  // Best practice. Usa get per assenze attese e scegli esplicitamente un valore di default se significativo.
  // Esercizi
  // 1. Aggiungi una chiave.
  // 2. Rimuovi b e prevedi get.
