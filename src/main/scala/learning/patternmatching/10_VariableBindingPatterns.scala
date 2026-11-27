package learning.patternmatching

/** Definizione. Un binding nomina il valore corrispondente a un sottopattern.
  * Finalità. Conservare l'intero valore dopo averne verificato la forma
  * interna. Sintassi. Usa nome @ pattern per conservare l'intero valore
  * selezionato.
  */
object VariableBindingPatterns:
  // Esempio fondamentale. Usa nome @ pattern per conservare l'intero valore selezionato.
  def nonEmpty(xs: List[Int]): Option[List[Int]] = xs match
    case whole @ (_ :: _) => Some(whole)
    case Nil              => None

  // Esempi aggiuntivi.
  def positive(value: Option[Int]): Option[Int] = value match
    case whole @ Some(n) if n > 0 => whole
    case _                        => None

  // Semantica. Il nome esterno e i nomi interni sono disponibili nel ramo.
  // Confronto con Java. Un controllo con instanceof può conservare l'intero riferimento, mentre Java non usa @ per legarlo a un pattern annidato.
  // Errori comuni. Un nome introdotto nel caso non è visibile negli altri casi.
  // Best practice. Assegna un nome all'intero valore solo quando serve al ramo.
  // Esercizi
  // 1. Lega il suffisso di una lista.
  // 2. Mantieni una coppia con primo valore positivo.
