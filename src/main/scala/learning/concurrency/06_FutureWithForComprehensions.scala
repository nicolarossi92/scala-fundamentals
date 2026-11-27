package learning.concurrency

/** Definizione. Una comprehension coordina passi asincroni con dipendenze fra
  * risultati. Finalità. Scrivere una catena asincrona dipendente con una
  * sintassi lineare. Sintassi. Usa for con yield e confrontalo con flatMap e
  * map.
  */
object FutureWithForComprehensions:
  // Esempio fondamentale. Usa for con yield e confrontalo con flatMap e map.
  import scala.concurrent.{ExecutionContext, Future}
  def total(first: Future[Int], next: Int => Future[Int])(using
      ExecutionContext
  ): Future[Int] = for
    a <- first
    b <- next(a)
  yield a + b

  // Esempi aggiuntivi.
  def expanded(first: Future[Int], next: Int => Future[Int])(using
      ExecutionContext
  ): Future[Int] =
    first.flatMap(a => next(a).map(b => a + b))
  def show(value: Future[Int])(using ExecutionContext): Unit =
    for n <- value if n > 0 do println(n)
  def expandedShow(value: Future[Int])(using ExecutionContext): Unit =
    value.withFilter(_ > 0).foreach(n => println(n))

  // Semantica. Il secondo task viene creato solo dopo il primo successo in questo esempio. Una guardia falsa su Future produce un fallimento e foreach visita soltanto un successo.
  // Confronto con Java. CompletableFuture può esprimere la dipendenza con thenCompose.
  // Errori comuni. Creare entrambi i Future prima del for permette che partano prima di raggiungere il rispettivo generatore.
  // Best practice. Decidi esplicitamente se creare i task prima della comprehension o nel generatore che li usa.
  // Esercizi
  // 1. Aggiungi un terzo passo dipendente.
  // 2. Mostra il desugaring di un yield con guardia.
