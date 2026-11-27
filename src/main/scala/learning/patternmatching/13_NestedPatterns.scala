package learning.patternmatching

/** Definizione. I pattern possono analizzare componenti interne ricorsivamente.
  * Finalità. Verificare insieme la forma esterna e quella delle sue componenti.
  * Sintassi. Colloca il sottopattern direttamente nella posizione del
  * componente.
  */
object NestedPatterns:
  // Esempio fondamentale. Colloca il sottopattern direttamente nella posizione del componente.
  def read(value: Option[(String, Int)]): Int = value match
    case Some(("id", n)) => n
    case _               => 0

  // Esempi aggiuntivi.
  case class Person(name: String, age: Option[Int])
  def adult(person: Person): Boolean = person match
    case Person(_, Some(age)) if age >= 18 => true
    case _                                 => false

  // Semantica. Tutte le parti devono corrispondere prima della guardia.
  // Confronto con Java. Java consente record patterns annidati per le proprie strutture nominali.
  // Errori comuni. Some(n) su Option di coppia lega la coppia intera, non il suo secondo valore.
  // Best practice. Nei pattern molto profondi, separa i controlli se migliora la leggibilità.
  // Esercizi
  // 1. Distingui Some e None interni.
  // 2. Aggiungi una guardia sul nome.
