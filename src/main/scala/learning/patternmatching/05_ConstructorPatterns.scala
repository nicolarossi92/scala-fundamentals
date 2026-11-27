package learning.patternmatching

/** Definizione. I pattern di costruttore estraggono i componenti di un caso.
  * Finalità. Estrarre componenti nominali al momento della selezione. Sintassi.
  * Usa Nome(componenti) nel case.
  */
object ConstructorPatterns:
  // Esempio fondamentale. Usa Nome(componenti) nel case.
  case class Point(x: Int, y: Int)
  val Point(x, y) = Point(2, 3)

  // Esempi aggiuntivi.
  def onAxis(point: Point): Boolean = point match
    case Point(0, _) => true
    case Point(_, 0) => true
    case _           => false

  // Semantica. Il companion della case class fornisce l'estrazione usata dal pattern.
  // Confronto con Java. Java ha record patterns per componenti nominali.
  // Errori comuni. Un pattern con arità diversa da quella dell'estrattore fallisce.
  // Best practice. Usa _ per le componenti irrilevanti invece di creare legami inutilizzati.
  // Esercizi
  // 1. Riconosci l'origine prima degli assi.
  // 2. Estrai una coordinata.
