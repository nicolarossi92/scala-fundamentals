package learning.patternmatching

/** Definizione. Le alternative condividono un unico risultato tra più pattern.
  * Finalità. Evitare rami duplicati per lo stesso comportamento. Sintassi.
  * Collega i pattern con la barra verticale.
  */
object AlternativePatterns:
  // Esempio fondamentale. Collega i pattern con la barra verticale.
  def enabled(flag: String): Boolean = flag match
    case "yes" | "y" => true
    case _           => false

  // Esempi aggiuntivi.
  def boundary(n: Int): Boolean = n match
    case 0 | 100 => true
    case _       => false

  // Semantica. Il ramo viene eseguito se almeno un'alternativa corrisponde.
  // Confronto con Java. Java switch consente più etichette nello stesso ramo.
  // Errori comuni. In Scala 3.3 le alternative non legano variabili ordinarie.
  // Best practice. Raggruppa alternative brevi e semanticamente equivalenti.
  // Esercizi
  // 1. Aggiungi yes in maiuscolo.
  // 2. Raggruppa tre valori numerici.
