package learning.functions

/** Definizione. L'applicazione parziale fissa alcuni argomenti di una funzione.
  * Finalità. Specializzare un calcolo senza copiarne il corpo. Sintassi.
  * Inoltra gli argomenti fissati con una lambda o applica una lista di un
  * metodo.
  */
object PartialApplication {
  // Esempio fondamentale. Inoltra gli argomenti fissati con una lambda o applica una lista di un metodo.
  def difference(left: Int, right: Int): Int = left - right
  val fromTen: Int => Int = right => difference(10, right)

  // Esempi aggiuntivi. Specializzare un calcolo senza copiarne il corpo.
  def surround(prefix: String)(text: String): String = prefix + text
  val tagged: String => String = surround("#")

  // Semantica. La funzione risultante può essere totale sul nuovo dominio.
  // Confronto con Java. Java può catturare gli argomenti fissati in una lambda.
  // Errori comuni. PartialFunction descrive invece un dominio limitato.
  // Best practice. Rendi evidente quale argomento è stato fissato.
  // Esercizi
  // 1. Fissa l'argomento destro.
  // 2. Salva due specializzazioni di surround.
}
