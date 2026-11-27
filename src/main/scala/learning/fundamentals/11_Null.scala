package learning.fundamentals

/** Definizione. Null è il tipo del letterale null, ammesso nei tipi riferimento
  * con le opzioni del progetto. Finalità. Interoperare con API JVM che
  * rappresentano l'assenza con null. Sintassi. Scrivi null per il valore e
  * Option(value) per racchiudere un riferimento nullable.
  */
object Null {
  // Esempio fondamentale. Scrivi null per il valore e Option(value) per racchiudere un riferimento nullable.
  val missing: String = null

  // Esempi aggiuntivi. Interoperare con API JVM che rappresentano l'assenza con null.
  def normalize(input: String): Option[String] =
    Option(input).map(_.trim).filter(_.nonEmpty)

  // Semantica. Option(null) produce None. Con explicit nulls le firme Scala nullable usano un'unione con Null.
  // Confronto con Java. Le API Java possono restituire null anche quando la firma mostra soltanto String.
  // Errori comuni. missing.length lancia NullPointerException se valutato.
  // Best practice. Converti null al confine dell'API e lavora con Option nel dominio.
  // Esercizi
  // 1. Prova normalize con spazi e con null.
  // 2. Confronta Some(null) e Option(null).
}
