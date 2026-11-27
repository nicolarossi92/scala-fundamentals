package learning.concurrency

/** Definizione. Un'operazione bloccante trattiene il thread, mentre una
  * continuazione può attendere senza occupare quel thread. Finalità. Prevenire
  * l'occupazione inutile dei worker che eseguono continuazioni. Sintassi. Usa
  * map per una continuazione e scala.concurrent.blocking per segnalare un
  * blocco al contesto.
  */
object BlockingVsNonBlocking:
  // Esempio fondamentale. Usa map per una continuazione e scala.concurrent.blocking per segnalare un blocco al contesto.
  import scala.concurrent.{ExecutionContext, Future, blocking}
  def doubled(source: Future[Int])(using ExecutionContext): Future[Int] =
    source.map(_ * 2)

  // Esempi aggiuntivi.
  def read(path: java.nio.file.Path)(using
      ioContext: ExecutionContext
  ): Future[String] =
    Future(blocking(java.nio.file.Files.readString(path)))

  // Semantica. blocking è un'indicazione facoltativa per il contesto e non converte l'I/O bloccante in I/O non bloccante.
  // Confronto con Java. Future.get Java blocca il thread chiamante, mentre le continuazioni di CompletableFuture non richiedono quell'attesa.
  // Errori comuni. Racchiudere una lettura in Future la sposta su un worker, che rimane occupato.
  // Best practice. Usa un contesto dedicato per I/O bloccante e metti limiti alla concorrenza.
  // Esercizi
  // 1. Indica un contesto separato per read.
  // 2. Confronta map con Await.result.
