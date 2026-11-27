package learning.concurrency

/** Definizione. Future[A] rappresenta un risultato asincrono che può riuscire o
  * fallire. Finalità. Comporre un risultato differito senza attendere nel
  * thread della chiamata. Sintassi. Usa Future(corpo) con un ExecutionContext
  * disponibile.
  */
object FutureExamples:
  // Esempio fondamentale. Usa Future(corpo) con un ExecutionContext disponibile.
  import scala.concurrent.{ExecutionContext, Future}
  def compute()(using ExecutionContext): Future[Int] = Future(6 * 7)

  // Esempi aggiuntivi.
  def increment(source: Future[Int])(using ExecutionContext): Future[Int] =
    source.map(_ + 1)
  val completed = Future.successful(4)

  // Semantica. Future.apply sottomette il calcolo subito e condivide un singolo esito; non descrive un effetto pigro o cancellabile in generale.
  // Confronto con Java. CompletableFuture.supplyAsync offre un'analogia di avvio asincrono.
  // Errori comuni. Leggere value prima del completamento può dare None.
  // Best practice. Costruisci il Future nel punto in cui vuoi avviare il lavoro e non assumere possibilità di annullamento.
  // Esercizi
  // 1. Confronta successful e apply.
  // 2. Attacca due map alla stessa istanza.
