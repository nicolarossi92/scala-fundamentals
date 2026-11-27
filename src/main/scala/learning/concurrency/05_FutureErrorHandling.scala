package learning.concurrency

/** Definizione. Un Future fallito contiene un Throwable che può essere
  * recuperato selettivamente. Finalità. Gestire fallimenti asincroni dopo che
  * il controllo è tornato al chiamante. Sintassi. Usa recover per un valore e
  * recoverWith per un Future alternativo.
  */
object FutureErrorHandling:
  // Esempio fondamentale. Usa recover per un valore e recoverWith per un Future alternativo.
  import scala.concurrent.{ExecutionContext, Future}
  def fallback(source: Future[Int])(using ExecutionContext): Future[Int] =
    source.recover { case _: NumberFormatException => 0 }

  // Esempi aggiuntivi.
  def retryMissing(source: Future[String], retry: () => Future[String])(using
      ExecutionContext
  ): Future[String] =
    source.recoverWith { case _: NoSuchElementException => retry() }

  // Semantica. Un errore non coperto dal pattern continua a propagarsi. Le eccezioni NonFatal del corpo sono normalmente catturate dal Future.
  // Confronto con Java. CompletableFuture offre exceptionally e handle.
  // Errori comuni. Un try/catch attorno alla sola creazione non intercetta il fallimento asincrono successivo.
  // Best practice. Recupera errori previsti con pattern specifici e lascia propagare gli altri.
  // Esercizi
  // 1. Recupera un solo tipo di errore.
  // 2. Trasforma il successo e lascia propagare gli altri errori.
