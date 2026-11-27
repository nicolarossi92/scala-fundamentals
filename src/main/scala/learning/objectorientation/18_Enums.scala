package learning.objectorientation

/** Definizione. Un enum raggruppa alternative anche con dati diversi. Finalità.
  * Modellare alternative denominate, eventualmente con dati propri. Sintassi.
  * Usa enum e dichiara i case nel corpo.
  */
object Enums:
  // Esempio fondamentale. Usa enum e dichiara i case nel corpo.
  enum Direction:
    case Left, Right

  // Esempi aggiuntivi.
  enum Reply:
    case Ok(message: String)
    case Timeout
  def read(reply: Reply): String = reply match
    case Reply.Ok(message) => message
    case Reply.Timeout     => "attesa scaduta"

  // Semantica. I casi senza parametri sono singleton e quelli con parametri possono produrre più istanze.
  // Confronto con Java. Java enum rappresenta principalmente un insieme finito di istanze predefinite.
  // Errori comuni. Confondere il costruttore del caso parametrico con una sua istanza causa un errore di tipo.
  // Best practice. Usa un enum quando le alternative formano un insieme chiuso.
  // Esercizi
  // 1. Aggiungi una direzione.
  // 2. Inserisci un nuovo esito con un codice.
