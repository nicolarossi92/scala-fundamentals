package learning.patternmatching

/** Definizione. Un match esaustivo copre ogni caso del tipo d'ingresso.
  * Finalità. Fare emergere casi mancanti durante l'evoluzione del modello.
  * Sintassi. Enumera i casi noti di un tipo chiuso.
  */
object ExhaustivePatternMatching:
  // Esempio fondamentale. Enumera i casi noti di un tipo chiuso.
  enum Signal:
    case Go, Stop
  def label(signal: Signal): String = signal match
    case Signal.Go   => "vai"
    case Signal.Stop => "fermati"

  // Esempi aggiuntivi.
  def read(value: Option[Int]): Int = value match
    case Some(n) => n
    case None    => 0

  // Semantica. Il compilatore può avvisare dei casi mancanti, che al runtime possono causare MatchError.
  // Confronto con Java. Le espressioni switch Java richiedono copertura esaustiva.
  // Errori comuni. Una guardia anche plausibile non copre automaticamente tutto il caso.
  // Best practice. Evita il jolly sui tipi chiusi quando una nuova alternativa richiede una decisione esplicita.
  // Esercizi
  // 1. Aggiungi Slow e controlla il diagnostico.
  // 2. Sostituisci il jolly in un match su Option.
