package learning.functionalprogramming

/** Definizione. traverse applica una funzione contestuale a ogni elemento e
  * riporta il contesto all'esterno. Finalità. Convertire e raccogliere
  * risultati contestuali preservando la forma della struttura. Sintassi.
  * Specializza la firma a List[A] e A => Option[B] per ottenere
  * Option[List[B]].
  */
object Traverse:
  // Esempio fondamentale. Specializza la firma a List[A] e A => Option[B] per ottenere Option[List[B]].
  def traverse[A, B](xs: List[A])(f: A => Option[B]): Option[List[B]] =
    xs.foldLeft(Option(List.empty[B])) { (acc, item) =>
      acc.flatMap(reversed => f(item).map(_ :: reversed))
    }.map(_.reverse)

  // Esempi aggiuntivi.
  val valid = traverse(List("1", "2"))(_.toIntOption)
  val invalid = traverse(List("1", "x"))(_.toIntOption)

  // Versione polimorfica. L'operazione di combinazione dipende solo
  // dai contesti forniti, quindi bastano pure e map2.
  trait Applicative[F[_]]:
    def pure[A](value: A): F[A]
    def map2[A, B, C](first: F[A], second: F[B])(f: (A, B) => C): F[C]

  def traverseWith[F[_], A, B](xs: List[A])(f: A => F[B])(using
      app: Applicative[F]
  ): F[List[B]] =
    // Accumula con :: in tempo costante per elemento.
    val reversed = xs.foldLeft(app.pure(List.empty[B])) { (acc, item) =>
      app.map2(acc, f(item))((tail, value) => value :: tail)
    }
    app.map2(reversed, app.pure(()))((items, _) => items.reverse)

  given Applicative[Option] with
    def pure[A](value: A): Option[A] = Some(value)
    def map2[A, B, C](first: Option[A], second: Option[B])(
        f: (A, B) => C
    ): Option[C] =
      first.flatMap(a => second.map(b => f(a, b)))

  val generic: Option[List[Int]] = traverseWith(List("1", "2"))(_.toIntOption)

  // Semantica. La versione specializzata salta f dopo None. Nella versione
  // generica f viene invocata per ogni elemento perché map2 prende i parametri
  // per valore. Entrambe ripristinano l'ordine con reverse.
  // Confronto con Java. Java può implementare l'equivalente con loop e Optional.
  // Errori comuni. map da solo produce List[Option[B]], lasciando i fallimenti all'interno.
  // Best practice. Documenta se la funzione smette di essere invocata al primo fallimento.
  // Esercizi
  // 1. Restituisci Either per mantenere l'errore.
  // 2. Prevedi il risultato della lista vuota.
