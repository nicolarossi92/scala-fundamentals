package learning.concurrency

/** Definizione. Un calcolo asincrono consegna il risultato indipendentemente
  * dal ritorno immediato del chiamante. Finalità. Adattare esiti consegnati
  * tramite callback a combinatori di Future. Sintassi. Modella un'API a
  * callback con Promise e risolvi il Future al completamento.
  */
object AsynchronousComputation:
  // Esempio fondamentale. Modella un'API a callback con Promise e risolvi il Future al completamento.
  import scala.concurrent.{ExecutionContext, Future, Promise}
  import scala.util.Try
  import scala.util.control.NonFatal
  def fromCallback[A](register: (Try[A] => Unit) => Unit): Future[A] =
    val result = Promise[A]()
    try register(outcome => { val _ = result.tryComplete(outcome) })
    catch
      case NonFatal(error) =>
        val _ = result.tryFailure(error)
    result.future

  // Esempi aggiuntivi.
  def example()(using ExecutionContext): Future[Int] =
    fromCallback[Int](complete =>
      summon[ExecutionContext].execute(() => complete(Try(21 * 2)))
    )

  // Semantica. Il callback può essere chiamato dopo il ritorno e il primo esito osservato completa la Promise.
  // Confronto con Java. Java può adattare callback con CompletableFuture.complete.
  // Errori comuni. Un callback mai invocato lascia il Future indefinitamente incompleto.
  // Best practice. Definisci chi garantisce che ogni registrazione completi o possa fallire.
  // Esercizi
  // 1. Adatta un callback che segnala un errore.
  // 2. Considera una registrazione che completa due volte.
