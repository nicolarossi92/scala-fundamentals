package learning.errorhandling

/** Definizione. Un errore tipizzato descrive nel contratto i fallimenti
  * previsti dal dominio. Finalità. Documentare e rendere elaborabili gli errori
  * previsti dall'API. Sintassi. Definisci un enum e restituisci Either[Errore,
  * Risultato].
  */
object TypedErrorModeling:
  // Esempio fondamentale. Definisci un enum e restituisci Either[Errore, Risultato].
  enum AgeError:
    case NotAnInteger
    case Negative(value: Int)

  // Esempi aggiuntivi.
  def age(raw: String): Either[AgeError, Int] =
    raw.toIntOption.toRight(AgeError.NotAnInteger).flatMap { n =>
      if n < 0 then Left(AgeError.Negative(n)) else Right(n)
    }

  // Semantica. La firma limita gli errori attesi e il match sul tipo chiuso consente il controllo di esaustività; eventuali eccezioni estranee restano eccezioni.
  // Confronto con Java. Le eccezioni checked Java sono dichiarate ma usano il flusso eccezionale; un tipo sealed può invece modellare valori.
  // Errori comuni. Convertire tutto a String perde la struttura interrogabile dell'errore.
  // Best practice. Usa alternative stabili e aggiungi ai casi soltanto i dati utili al chiamante.
  // Esercizi
  // 1. Aggiungi un limite superiore.
  // 2. Trasforma ogni errore in un messaggio utente.
