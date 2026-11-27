package learning.patternmatching

/** Definizione. Un pattern letterale riconosce un valore specifico. Finalità.
  * Riconoscere pochi valori noti senza scrivere confronti ripetuti. Sintassi.
  * Scrivi il letterale direttamente dopo case.
  */
object LiteralPatterns:
  // Esempio fondamentale. Scrivi il letterale direttamente dopo case.
  def isZero(n: Int): Boolean = n match
    case 0 => true
    case _ => false

  // Esempi aggiuntivi.
  def protocol(port: Int): String = port match
    case 80  => "http"
    case 443 => "https"
    case _   => "altro"

  // Semantica. Il valore viene confrontato con il letterale secondo le regole del match.
  // Confronto con Java. Le etichette costanti di switch coprono casi simili.
  // Errori comuni. Un nome minuscolo non vincolato introduce una variabile.
  // Best practice. Usa un enum per un insieme chiuso che cresce o richiede dati propri.
  // Esercizi
  // 1. Aggiungi la porta 22.
  // 2. Scrivi un match su Char.
