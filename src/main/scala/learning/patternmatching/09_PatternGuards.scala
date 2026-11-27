package learning.patternmatching

/** Definizione. Una guardia aggiunge un predicato a un pattern già riuscito.
  * Finalità. Selezionare un sottoinsieme che la sola forma del dato non
  * identifica. Sintassi. Scrivi case pattern if condizione => risultato.
  */
object PatternGuards:
  // Esempio fondamentale. Scrivi case pattern if condizione => risultato.
  def positive(n: Int): Boolean = n match
    case value if value > 0 => true
    case _                  => false

  // Esempi aggiuntivi.
  def discount(order: (Int, Boolean)): Int = order match
    case (amount, true) if amount >= 100 => 10
    case _                               => 0

  // Semantica. Se la guardia è falsa la selezione prosegue con i casi successivi.
  // Confronto con Java. Java moderno consente guardie when in switch con pattern.
  // Errori comuni. Una guardia può impedire che un match sia esaustivo.
  // Best practice. Mantieni le guardie pure e verifica la copertura dopo averle introdotte.
  // Esercizi
  // 1. Aggiungi uno sconto intermedio.
  // 2. Riconosci stringhe non vuote.
