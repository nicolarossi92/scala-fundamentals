package learning.errorhandling

/** Definizione. Success e Failure sono le alternative concrete di Try.
  * Finalità. Ispezionare l'esito conservando il valore o l'eccezione originale.
  * Sintassi. Costruisci i casi o riconoscili con pattern matching.
  */
object SuccessAndFailure:
  // Esempio fondamentale. Costruisci i casi o riconoscili con pattern matching.
  import scala.util.{Failure, Success, Try}
  val success: Try[Int] = Success(2)

  // Esempi aggiuntivi.
  val failure: Try[Int] = Failure(new NumberFormatException("formato"))
  def label(value: Try[Int]): String = value match
    case Success(n)     => n.toString
    case Failure(error) => error.getClass.getSimpleName

  // Semantica. Failure conserva il Throwable originale; costruirlo non rilancia l'eccezione.
  // Confronto con Java. CompletableFuture distingue completamento normale ed eccezionale ma è un'astrazione asincrona.
  // Errori comuni. Failure(error).get rilancia l'errore.
  // Best practice. Recupera solo gli errori per i quali hai davvero un valore sostitutivo.
  // Esercizi
  // 1. Aggiungi un recupero selettivo.
  // 2. Trasforma Success in Option.
