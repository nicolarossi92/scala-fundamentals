package learning.functions

/** Definizione. Una PartialFunction descrive una trasformazione definita solo
  * su alcuni input. Finalità. Unire selezione e trasformazione per i dati nel
  * dominio. Sintassi. Assegna un blocco case a PartialFunction[A, B].
  */
object PartialFunctions {
  // Esempio fondamentale. Assegna un blocco case a PartialFunction[A, B].
  val positive: PartialFunction[Int, Int] = { case n if n > 0 => n * 2 }

  // Esempi aggiuntivi. Unire selezione e trasformazione per i dati nel dominio.
  val selected = List(-1, 0, 3).collect(positive)
  val safe: Option[Int] = positive.lift(-1)

  // Semantica. isDefinedAt controlla il dominio e lift converte l'indefinito in None.
  // Confronto con Java. Java può combinare Predicate e Function.
  // Errori comuni. positive(-1) lancia MatchError.
  // Best practice. Usa collect, lift o applyOrElse per gestire gli input esclusi.
  // Esercizi
  // 1. Includi lo zero.
  // 2. Combina due funzioni con orElse.
}
