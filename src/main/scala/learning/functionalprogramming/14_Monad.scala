package learning.functionalprogramming

/** Definizione. Una Monad permette di scegliere il passo successivo in base al
  * valore già prodotto nel contesto. Finalità. Collegare calcoli contestuali
  * nei quali il prossimo passo dipende dal risultato corrente. Sintassi.
  * Definisci pure e flatMap, poi verifica unità e associatività.
  */
object Monad:
  // Esempio fondamentale. Definisci pure e flatMap, poi verifica unità e associatività.
  trait Monad[F[_]]:
    def pure[A](value: A): F[A]
    def flatMap[A, B](fa: F[A])(next: A => F[B]): F[B]
  val option: Monad[Option] = new Monad[Option]:
    def pure[A](value: A): Option[A] = Some(value)
    def flatMap[A, B](fa: Option[A])(next: A => Option[B]): Option[B] =
      fa.flatMap(next)

  // Esempi aggiuntivi.
  import option.*
  val f: Int => Option[Int] = n => Option.when(n > 0)(n + 1)
  val g: Int => Option[String] = n => Some(n.toString)
  val value: Option[Int] = Some(2)
  val leftIdentity = flatMap(pure(2))(f) == f(2)
  val rightIdentity = flatMap(value)(n => pure(n)) == value
  val associativity =
    flatMap(flatMap(value)(f))(g) == flatMap(value)(n => flatMap(f(n))(g))

  // Semantica. L'unità sinistra fornisce il valore direttamente a f, quella destra non cambia il contenitore e l'associatività consente di raggruppare la catena.
  // Confronto con Java. Optional.flatMap Java è un'operazione analoga per quel contenitore.
  // Errori comuni. Restituire un Option annidato con map non equivale a concatenare tramite flatMap.
  // Best practice. Usa flatMap se il nuovo passo produce lo stesso contesto e map per trasformazioni ordinarie.
  // Esercizi
  // 1. Verifica le leggi con None.
  // 2. Implementa la Monad di List.
