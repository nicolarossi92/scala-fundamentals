package learning.patternmatching

/** Definizione. Un estrattore offre una vista del dato usabile nei pattern.
  * Finalità. Riutilizzare un controllo di forma nelle selezioni a pattern.
  * Sintassi. Dichiara unapply; Boolean è sufficiente per un pattern senza
  * componenti.
  */
object Extractors:
  // Esempio fondamentale. Dichiara unapply; Boolean è sufficiente per un pattern senza componenti.
  object Even:
    def unapply(n: Int): Boolean = n % 2 == 0

  // Esempi aggiuntivi.
  def describe(n: Int): String = n match
    case Even() => "pari"
    case _      => "dispari"

  // Semantica. Il compilatore invoca unapply per verificare se il valore corrisponde.
  // Confronto con Java. I record patterns Java estraggono componenti dichiarate dal tipo.
  // Errori comuni. Even(value) è invalido perché questo estrattore non espone componenti.
  // Best practice. Usa un estrattore booleano quando non servono componenti.
  // Esercizi
  // 1. Scrivi un estrattore booleano per negativi.
  // 2. Combina estrattore e guardia.
