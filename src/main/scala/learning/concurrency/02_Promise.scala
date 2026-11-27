package learning.concurrency

/** Definizione. Una Promise è il lato scrivibile associato a un Future.
  * Finalità. Adattare callback e fonti esterne che comunicano l'esito in un
  * secondo momento. Sintassi. Crea Promise[A] e completa con success, failure o
  * tryComplete.
  */
object PromiseExamples:
  // Esempio fondamentale. Crea Promise[A] e completa con success, failure o tryComplete.
  import scala.concurrent.{Future, Promise}
  val pending = Promise[Int]()
  val view: Future[Int] = pending.future

  // Esempi aggiuntivi.
  def completeOnce(value: Int): (Boolean, Boolean) =
    val promise = Promise[Int]()
    (promise.trySuccess(value), promise.trySuccess(value + 1))

  // Semantica. La transizione iniziale vince, le successive trySuccess restituiscono false.
  // Confronto con Java. CompletableFuture riunisce vista e completamento in un oggetto.
  // Errori comuni. Una seconda chiamata a success lancia se il risultato è già definito.
  // Best practice. Esporre future ai consumatori mantiene il completamento sotto il controllo del produttore.
  // Esercizi
  // 1. Completa con un errore.
  // 2. Confronta future.value prima e dopo il completamento.
