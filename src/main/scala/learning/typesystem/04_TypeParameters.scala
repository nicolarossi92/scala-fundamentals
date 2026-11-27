package learning.typesystem

/** Definizione. I parametri di tipo dichiarano posizioni variabili nelle firme.
  * Finalità. Distinguere le posizioni indipendenti di un modello generico.
  * Sintassi. Usa nomi distinti in [A, B] per tipi indipendenti.
  */
object TypeParameters:
  // Esempio fondamentale. Usa nomi distinti in [A, B] per tipi indipendenti.
  case class Entry[K, V](key: K, value: V)

  // Esempi aggiuntivi.
  def swap[A, B](entry: Entry[A, B]): Entry[B, A] =
    Entry(entry.value, entry.key)
  val swapped: Entry[Int, String] = swap(Entry("a", 1))

  // Semantica. L'ordine dei parametri consente al compilatore di distinguere chiavi e valori anche dopo lo scambio.
  // Confronto con Java. Java usa Entry<K, V> in modo simile.
  // Errori comuni. Riutilizzare lo stesso parametro impone un tipo comune anziché preservare due tipi distinti.
  // Best practice. Preferisci nomi descrittivi quando una singola lettera non chiarisce il ruolo.
  // Esercizi
  // 1. Aggiungi una terza componente.
  // 2. Crea un metodo che scambi due componenti diverse.
