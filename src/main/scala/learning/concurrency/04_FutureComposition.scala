package learning.concurrency

/** Definizione. I combinatori di Future collegano risultati asincroni senza
  * attesa esplicita del chiamante. Finalità. Collegare o combinare più
  * risultati asincroni preservando la propagazione degli errori. Sintassi. Usa
  * map per trasformazioni sincrone, flatMap per passi che restituiscono Future
  * e zip per esiti indipendenti.
  */
object FutureComposition:
  // Esempio fondamentale. Usa map per trasformazioni sincrone, flatMap per passi che restituiscono Future e zip per esiti indipendenti.
  import scala.concurrent.{ExecutionContext, Future}
  def doubled(source: Future[Int])(using ExecutionContext): Future[Int] =
    source.map(_ * 2)

  // Esempi aggiuntivi.
  def chain(source: Future[Int], lookup: Int => Future[String])(using
      ExecutionContext
  ): Future[String] =
    source.flatMap(lookup)
  def together(left: Future[Int], right: Future[Int])(using
      ExecutionContext
  ): Future[Int] =
    left.zip(right).map { case (a, b) => a + b }

  // Semantica. flatMap attende logicamente il successo prima di invocare il passo; zip non avvia Future ricevuti già creati.
  // Confronto con Java. CompletableFuture offre thenApply, thenCompose e thenCombine.
  // Errori comuni. map(lookup) annida il secondo Future.
  // Best practice. Usa flatMap per passi dipendenti e avvia separatamente quelli indipendenti.
  // Esercizi
  // 1. Concatena tre passi.
  // 2. Somma tre risultati indipendenti.
