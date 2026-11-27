package learning.functions

/** Definizione. Un parametro ripetuto accetta zero o più valori omogenei.
  * Finalità. Accettare più elementi senza richiedere la costruzione di una
  * raccolta. Sintassi. Dichiara Tipo* alla fine della lista e usa sequenza* per
  * espanderla.
  */
object RepeatedParameters {
  // Esempio fondamentale. Dichiara Tipo* alla fine della lista e usa sequenza* per espanderla.
  def total(values: Int*): Int = values.sum
  val small = total(1, 2)

  // Esempi aggiuntivi. Accettare più elementi senza richiedere la costruzione di una raccolta.
  val batch = Vector(3, 4, 5)
  val expanded = total(batch*)
  val empty = total()

  // Semantica. Il corpo riceve gli elementi come Seq.
  // Confronto con Java. I varargs Java sono array nel corpo.
  // Errori comuni. total(batch) passa un Vector dove serve Int.
  // Best practice. Accetta una Seq ordinaria se gli input sono già aggregati.
  // Esercizi
  // 1. Aggiungi un prefisso fisso.
  // 2. Espandi una List vuota.
}
