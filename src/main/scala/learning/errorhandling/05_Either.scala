package learning.errorhandling

/** Definizione. Either rappresenta due alternative tipizzate, convenzionalmente
  * errore e successo. Finalità. Comporre successi conservando l'errore senza
  * ricorrere a throw. Sintassi. Usa Either[E, A], Left per E e Right per A.
  */
object EitherExamples:
  // Esempio fondamentale. Usa Either[E, A], Left per E e Right per A.
  def parse(raw: String): Either[String, Int] =
    raw.toIntOption.toRight("intero richiesto")

  // Esempi aggiuntivi.
  val doubled = parse("21").map(_ * 2)
  val rejected = parse("x").map(_ * 2)

  // Semantica. map e flatMap lavorano sul Right e propagano Left come dato.
  // Confronto con Java. Java standard non ha un tipo Either generale.
  // Errori comuni. Restituire Right con un messaggio d'errore lo tratta come successo.
  // Best practice. Scegli un tipo d'errore strutturato se esistono più casi significativi.
  // Esercizi
  // 1. Cambia il tipo d'errore in un enum.
  // 2. Estrai il risultato con fold.
