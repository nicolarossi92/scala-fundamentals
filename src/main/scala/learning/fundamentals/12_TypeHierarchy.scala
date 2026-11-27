package learning.fundamentals

/** Definizione. Any è la radice, AnyVal raggruppa i tipi valore, AnyRef i
  * riferimenti e Matchable indica valori strutturalmente ispezionabili.
  * Finalità. Distinguere limiti generici e possibilità di pattern matching.
  * Sintassi. Usa Any per valori eterogenei e Matchable per un parametro da
  * analizzare con pattern.
  */
object TypeHierarchy {
  // Esempio fondamentale. Usa Any per valori eterogenei e Matchable per un parametro da analizzare con pattern.
  val number: AnyVal = 7
  val text: AnyRef = "testo"
  val both: List[Any] = List(number, text)

  // Esempi aggiuntivi. Distinguere limiti generici e possibilità di pattern matching.
  def describe(value: Matchable): String = value match {
    case n: Int => s"Intero: $n"
    case _      => "Altro"
  }

  // Semantica. La rappresentazione JVM può richiedere boxing. Matchable è distinto da Any nella gerarchia statica.
  // Confronto con Java. Any è più ampio di Object perché comprende anche i tipi valore Scala.
  // Errori comuni. Usare Any dove il metodo richiede Int perde l'informazione statica necessaria alla chiamata.
  // Best practice. Usa il tipo più preciso che esprime il contratto.
  // Esercizi
  // 1. Aggiungi un caso per String.
  // 2. Assegna un Boolean ad AnyVal e un List[Int] ad AnyRef.
}
