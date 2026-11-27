package learning.scalasyntax

/** Definizione. Un tipo wildcard accetta un argomento di tipo sconosciuto alla
  * firma. Finalità. Accettare una famiglia di valori senza dipendere dal tipo
  * esatto degli elementi. Sintassi. Scrivi ? in un tipo applicato e ? <: Limite
  * per un limite superiore.
  */
object WildcardTypes:
  // Esempio fondamentale. Scrivi ? in un tipo applicato e ? <: Limite per un limite superiore.
  def size(values: List[?]): Int = values.length

  // Esempi aggiuntivi.
  def total(values: List[? <: java.lang.Number]): Double =
    values.map(_.doubleValue()).sum
  val result = total(List(java.lang.Integer.valueOf(3)))

  // Semantica. Il compilatore consente solo le operazioni giustificate dalle informazioni note sul tipo catturato.
  // Confronto con Java. Java ha ? e ? extends con un ruolo simile.
  // Errori comuni. Una List[?] non consente di trattare automaticamente head come String.
  // Best practice. Usa un parametro nominato se devi esprimere una relazione tra il tipo di ingresso e quello di uscita.
  // Esercizi
  // 1. Accetta una collezione di riferimenti AnyRef.
  // 2. Definisci un metodo generico che preservi il tipo dell'elemento.
