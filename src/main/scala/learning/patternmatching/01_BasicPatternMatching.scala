package learning.patternmatching

/** Definizione. match seleziona il primo caso compatibile con un valore.
  * Finalità. Scegliere un risultato a partire dalla forma di un dato. Sintassi.
  * Scrivi valore match seguito da case pattern => espressione.
  */
object BasicPatternMatching:
  // Esempio fondamentale. Scrivi valore match seguito da case pattern => espressione.
  def label(n: Int): String = n match
    case 0 => "zero"
    case _ => "altro"

  // Esempi aggiuntivi.
  def size(text: String): Int = text match
    case ""   => 0
    case word => word.length

  // Semantica. Il match è un'espressione e restituisce il risultato del ramo scelto.
  // Confronto con Java. Java offre switch come espressione.
  // Errori comuni. Un caso jolly iniziale oscura quelli seguenti.
  // Best practice. Ordina i rami dalla forma più specifica a quella più generale.
  // Esercizi
  // 1. Aggiungi un ramo per uno.
  // 2. Restituisci una categoria numerica.
