package learning.errorhandling

/** Definizione. Left e Right costruiscono e destrutturano i due casi di Either.
  * Finalità. Costruire o interpretare ciascun lato di un risultato a due casi.
  * Sintassi. Usa Left(e), Right(a) e pattern o fold per interpretarli.
  */
object LeftAndRight:
  // Esempio fondamentale. Usa Left(e), Right(a) e pattern o fold per interpretarli.
  val denied: Either[String, Int] = Left("negato")
  val accepted: Either[String, Int] = Right(4)

  // Esempi aggiuntivi.
  def toText(result: Either[String, Int]): String =
    result.fold(error => s"Errore: $error", _.toString)
  val upperError = denied.left.map(_.toUpperCase)

  // Semantica. La proiezione left permette di trasformare il lato sinistro, mentre il map diretto agisce sul destro.
  // Confronto con Java. Java può modellare le due alternative con record e interfaccia sealed.
  // Errori comuni. Scambiare i rami di fold cambia il significato del risultato.
  // Best practice. Mantieni coerente la convenzione Left per fallimento lungo tutta l'API.
  // Esercizi
  // 1. Trasforma un errore in un codice.
  // 2. Riscrivi fold come match.
