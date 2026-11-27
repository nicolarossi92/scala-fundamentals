package learning.fundamentals

/** Definizione. Costrutti come if producono un valore utilizzabile. Finalità.
  * Calcolare il risultato vicino al punto in cui viene assegnato. Sintassi.
  * Scrivi if condizione then ramo else ramo.
  */
object ExpressionsVsStatements {
  // Esempio fondamentale. Scrivi if condizione then ramo else ramo.
  val label = if 3 > 0 then "positivo" else "non positivo"

  // Esempi aggiuntivi. Calcolare il risultato vicino al punto in cui viene assegnato.
  def fee(member: Boolean): Int =
    10 + (if member then 0 else 3)

  // Semantica. Viene valutato solo il ramo selezionato e il compilatore cerca un tipo compatibile per i risultati.
  // Confronto con Java. L'operatore ternario Java svolge un ruolo simile per le condizioni semplici.
  // Errori comuni. Un if senza else ha un ramo implicito di tipo Unit e può produrre un tipo più ampio del previsto.
  // Best practice. Scrivi entrambi i rami quando il risultato è un dato.
  // Esercizi
  // 1. Calcola uno sconto con un if.
  // 2. Scrivi un if annidato con tre esiti.
}
