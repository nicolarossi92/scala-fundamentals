package learning.objectorientation

/** Definizione. Un case object è un singleton adatto a un caso privo di
  * parametri. Finalità. Rappresentare un esito che non porta dati aggiuntivi.
  * Sintassi. Premetti case a object.
  */
object CaseObjects:
  // Esempio fondamentale. Premetti case a object.
  case object End

  // Esempi aggiuntivi.
  def describe(value: Any): String = value match
    case End => "fine"
    case _   => "altro"

  // Semantica. Il caso stabile confronta il valore con il singleton.
  // Confronto con Java. Un elemento enum Java può rappresentare un caso senza dati.
  // Errori comuni. End() richiede un apply che qui non esiste.
  // Best practice. Usa un caso parametrizzato quando le informazioni dipendono dalla singola istanza.
  // Esercizi
  // 1. Aggiungi Start.
  // 2. Riunisci i casi sotto un trait sealed.
