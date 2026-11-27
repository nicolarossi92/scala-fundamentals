package learning.patternmatching

/** Definizione. Un estrattore personalizzato può interpretare un valore senza
  * cambiarne il tipo. Finalità. Presentare una vista utile del dato senza
  * cambiare la sua rappresentazione. Sintassi. Restituisci Option di una coppia
  * per estrarre due componenti.
  */
object CustomExtractors:
  // Esempio fondamentale. Restituisci Option di una coppia per estrarre due componenti.
  object KeyValue:
    def unapply(raw: String): Option[(String, String)] =
      val parts = raw.split("=", 2)
      Option.when(parts.length == 2)((parts(0), parts(1)))

  // Esempi aggiuntivi.
  def lookup(raw: String): Option[String] = raw match
    case KeyValue("id", value) => Some(value)
    case _                     => None

  // Semantica. None fa fallire il pattern senza generare un'eccezione.
  // Confronto con Java. Java usa tipicamente un parser separato e poi destruttura il risultato.
  // Errori comuni. Un estrattore che lancia interrompe il match anziché far tentare il caso seguente.
  // Best practice. Tratta l'input malformato come mancata corrispondenza se questa è la semantica del parser.
  // Esercizi
  // 1. Rifiuta chiavi vuote.
  // 2. Riconosci una seconda chiave.
