package learning.errorhandling

/** Definizione. Try converte un calcolo che può lanciare in un dato contenente
  * successo o eccezione. Finalità. Isolare eccezioni di codice esistente dentro
  * un risultato manipolabile. Sintassi. Importa scala.util.Try e passagli
  * un'espressione per nome.
  */
object TryExamples:
  // Esempio fondamentale. Importa scala.util.Try e passagli un'espressione per nome.
  import scala.util.Try
  val parsed = Try("42".toInt)

  // Esempi aggiuntivi.
  def divide(raw: String, denominator: Int): Try[Int] =
    Try(raw.toInt).flatMap(n => Try(n / denominator))

  // Semantica. Il calcolo è immediato e le eccezioni NonFatal diventano Failure.
  // Confronto con Java. Java esprime spesso la stessa conversione con try/catch e un tipo risultato dedicato.
  // Errori comuni. Try non rende il calcolo pigro e non cattura tutti i Throwable.
  // Best practice. Usa Try intorno alla chiamata che può lanciare, mantenendo piccolo il blocco protetto.
  // Esercizi
  // 1. Converti un Try in Either.
  // 2. Confronta input invalido e divisore nullo.
