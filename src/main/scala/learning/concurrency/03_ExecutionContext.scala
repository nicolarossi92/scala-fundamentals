package learning.concurrency

/** Definizione. ExecutionContext esegue task e fornisce un canale per segnalare
  * errori. Finalità. Separare la scelta dei worker dal calcolo asincrono.
  * Sintassi. Richiedi using ExecutionContext e scegli l'implementazione al
  * confine dell'applicazione.
  */
object ExecutionContextExamples:
  // Esempio fondamentale. Richiedi using ExecutionContext e scegli l'implementazione al confine dell'applicazione.
  import scala.concurrent.{ExecutionContext, Future}
  def increment(value: Int)(using ExecutionContext): Future[Int] = Future(
    value + 1
  )

  // Esempi aggiuntivi.
  def useExecutor(
      value: Int,
      executor: java.util.concurrent.Executor
  ): Future[Int] =
    val context = ExecutionContext.fromExecutor(executor)
    increment(value)(using context)

  // Semantica. Il contesto governa la strategia di esecuzione; non garantisce un thread nuovo per ogni task.
  // Confronto con Java. Java espone Executor per il dispatch di task.
  // Errori comuni. Il pool globale non va saturato con operazioni bloccanti prolungate.
  // Best practice. Ricevi il contesto in firma e lasciane la gestione al componente proprietario.
  // Esercizi
  // 1. Sostituisci il contesto con uno controllato dal chiamante.
  // 2. Spiega chi possiede e chiude un ExecutorService.
