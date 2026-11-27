package learning.objectorientation

/** Definizione. unapply interpreta un valore in un pattern. Finalità. Separare
  * il riconoscimento di un valore dalla sua costruzione. Sintassi. Restituisci
  * Option[T] da unapply e usa Nome(x) in case.
  */
object UnapplyMethod:
  // Esempio fondamentale. Restituisci Option[T] da unapply e usa Nome(x) in case.
  object Positive:
    def unapply(n: Int): Option[Int] = Option.when(n > 0)(n)

  // Esempi aggiuntivi.
  def read(n: Int): Int = n match
    case Positive(value) => value
    case _               => 0

  // Semantica. Some indica successo e permette di legare il contenuto, None fa provare il caso seguente.
  // Confronto con Java. Java offre pattern per record con componenti dichiarate dal record.
  // Errori comuni. Definire apply da solo non definisce l'estrazione.
  // Best practice. Mantieni unapply economico e usa None per una mancata corrispondenza.
  // Esercizi
  // 1. Estrai il valore assoluto di un negativo.
  // 2. Scrivi un caso per zero.
