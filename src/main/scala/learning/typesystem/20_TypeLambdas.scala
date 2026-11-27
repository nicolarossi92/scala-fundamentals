package learning.typesystem

/** Definizione. Una type lambda definisce un costruttore di tipo anonimo.
  * Finalità. Adattare un costruttore di più argomenti a un'interfaccia che ne
  * richiede uno. Sintassi. Scrivi [A] =>> Tipo[A] fissando eventuali altri
  * argomenti.
  */
object TypeLambdas:
  // Esempio fondamentale. Scrivi [A] =>> Tipo[A] fissando eventuali altri argomenti.
  type WithError = [A] =>> Either[String, A]
  val good: WithError[Int] = Right(2)

  // Esempi aggiuntivi.
  trait Wrap[F[_]]:
    def make[A](value: A): F[A]
  val wrap: Wrap[WithError] = new Wrap[WithError] {
    def make[A](value: A): WithError[A] = Right(value)
  }

  // Semantica. Il compilatore controlla il numero di parametri del costruttore e conserva String come lato errore.
  // Confronto con Java. Java non ha type lambda per applicazione parziale di generici.
  // Errori comuni. Either ha due parametri e non soddisfa da solo F[_].
  // Best practice. Dai un nome alla type lambda se compare più volte nella stessa API.
  // Esercizi
  // 1. Fissa un altro tipo d'errore.
  // 2. Definisci una type lambda per coppie con un'etichetta.
