package learning.errorhandling

/** Definizione. Some e None sono le due alternative di Option. Finalità.
  * Esplicitare la forma concreta di un dato opzionale. Sintassi. Some(value)
  * contiene il valore, None è il caso vuoto.
  */
object SomeAndNone:
  // Esempio fondamentale. Some(value) contiene il valore, None è il caso vuoto.
  val present: Option[Int] = Some(4)
  val absent: Option[Int] = None

  // Esempi aggiuntivi.
  def label(value: Option[Int]): String = value match
    case Some(number) => s"valore $number"
    case None         => "assente"

  // Semantica. None estende Option[Nothing] e sfrutta la covarianza.
  // Confronto con Java. Java Optional espone of ed empty senza casi pubblici equivalenti.
  // Errori comuni. Some(null) conserva null; Option(null) lo elimina.
  // Best practice. Usa Option all'ingresso da fonti nullable e Some per dati che sai presenti.
  // Esercizi
  // 1. Confronta Some(0) e None.
  // 2. Gestisci un risultato opzionale in modo esaustivo.
