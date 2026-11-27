package learning.patternmatching

/** Definizione. Una dichiarazione val può destrutturare un valore. Finalità.
  * Legare i componenti di un risultato in una sola dichiarazione. Sintassi. Usa
  * val pattern = espressione con un pattern irrefutabile per il tipo statico.
  */
object VariableDeclarationPatterns:
  // Esempio fondamentale. Usa val pattern = espressione con un pattern irrefutabile per il tipo statico.
  val (host, port) = ("localhost", 8080)

  // Esempi aggiuntivi.
  case class Point(x: Int, y: Int)
  val Point(x, y) = Point(3, 4)
  val combined = x + y

  // Semantica. La dichiarazione valuta il lato destro e introduce i legami nello scope.
  // Confronto con Java. Java richiede spesso accessori separati fuori da uno switch con pattern.
  // Errori comuni. val Some(n) su Option[Int] è refutabile e può lanciare MatchError.
  // Best practice. Usa match o un combinatore quando il pattern può fallire.
  // Esercizi
  // 1. Destruttura una tripla.
  // 2. Usa match per gestire un risultato opzionale.
