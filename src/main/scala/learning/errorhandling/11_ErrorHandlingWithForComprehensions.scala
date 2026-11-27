package learning.errorhandling

/** Definizione. Una comprehension concatena operazioni che rappresentano il
  * fallimento nei tipi. Finalità. Interrompere una catena di passaggi quando
  * compare il primo fallimento rappresentato. Sintassi. Usa generatori dello
  * stesso contenitore e yield per il successo finale.
  */
object ErrorHandlingWithForComprehensions:
  // Esempio fondamentale. Usa generatori dello stesso contenitore e yield per il successo finale.
  def parse(raw: String): Either[String, Int] =
    raw.toIntOption.toRight("intero richiesto")

  // Esempi aggiuntivi.
  def sum(left: String, right: String): Either[String, Int] = for
    a <- parse(left)
    b <- parse(right)
  yield a + b
  def expanded(left: String, right: String): Either[String, Int] =
    parse(left).flatMap(a => parse(right).map(b => a + b))

  // Semantica. Il secondo passo viene invocato solo se il primo produce Right. Un throw nel corpo non diventa automaticamente Left.
  // Confronto con Java. Java usa flatMap esplicito per una catena di Optional.
  // Errori comuni. Either in Scala 3.3 non offre withFilter per una guardia generica.
  // Best practice. Scegli un tipo d'errore comune e usa flatMap esplicito se la traduzione rende più chiaro il controllo.
  // Esercizi
  // 1. Rendi esplicita una convalida come generatore.
  // 2. Rifai l'esempio con Option.
