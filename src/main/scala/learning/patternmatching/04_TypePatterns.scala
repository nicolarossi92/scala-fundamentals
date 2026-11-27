package learning.patternmatching

/** Definizione. Un pattern di tipo controlla un tipo disponibile a runtime.
  * Finalità. Discriminare tipi dei quali la rappresentazione è disponibile alla
  * JVM. Sintassi. Scrivi case nome: Tipo => e usa il nome con il tipo
  * ristretto.
  */
object TypePatterns:
  // Esempio fondamentale. Scrivi case nome: Tipo => e usa il nome con il tipo ristretto.
  def length(value: Matchable): Int = value match
    case text: String => text.length
    case _            => 0

  // Esempi aggiuntivi.
  def describe(value: Matchable): String = value match
    case n: Int    => s"intero $n"
    case s: String => s"testo $s"
    case _         => "altro"

  // Semantica. A causa dell'erasure molti argomenti generici non sono verificabili individualmente.
  // Confronto con Java. Java instanceof con pattern compie un controllo analogo.
  // Errori comuni. case xs: List[String] non verifica che gli elementi siano stringhe.
  // Best practice. Evita pattern su argomenti generici cancellati e controlla separatamente i dati necessari.
  // Esercizi
  // 1. Aggiungi un ramo Boolean.
  // 2. Classifica una lista controllandone anche gli elementi.
