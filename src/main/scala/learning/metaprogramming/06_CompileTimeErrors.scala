package learning.metaprogramming

/** Definizione. compiletime.error segnala durante l'espansione un uso non
  * ammesso. Finalità. Rifiutare chiamate con argomenti statici non ammessi
  * dall'API. Sintassi. Metti error con un messaggio costante in un ramo inline.
  */
object CompileTimeErrors:
  // Esempio fondamentale. Metti error con un messaggio costante in un ramo inline.
  import scala.compiletime.error
  inline def enabled(inline flag: Boolean): Unit =
    inline if flag then () else error("funzionalità disabilitata")

  // Esempi aggiuntivi.
  inline def positive(inline n: Int): Int =
    inline if n > 0 then n else error("intero positivo richiesto")
  val positiveNumber = positive(3)

  // Semantica. Il ramo selezionato può fermare la compilazione. Il ramo scartato non lancia un'eccezione a runtime.
  // Confronto con Java. Java può produrre diagnostici personalizzati con annotation processor.
  // Errori comuni. positive(0) interromperebbe la compilazione e quindi va lasciato in un commento.
  // Best practice. Mantieni i messaggi di errore specifici e convalida a runtime gli input dinamici.
  // Esercizi
  // 1. Aggiungi un limite superiore.
  // 2. Sostituisci la validazione statica con require e confronta quando fallisce.
