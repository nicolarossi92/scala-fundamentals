package learning.functionalprogramming

/** Definizione. Un Functor trasforma il contenuto di F mantenendone la
  * struttura attraverso map. Finalità. Trasformare valori contenuti senza
  * conoscere la rappresentazione concreta di F. Sintassi. Dichiara map[A,
  * B](fa: F[A])(f: A => B) e implementa un'istanza.
  */
object Functor:
  // Esempio fondamentale. Dichiara map[A, B](fa: F[A])(f: A => B) e implementa un'istanza.
  trait Functor[F[_]]:
    def map[A, B](fa: F[A])(f: A => B): F[B]
  val option: Functor[Option] = new Functor[Option]:
    def map[A, B](fa: Option[A])(f: A => B): Option[B] = fa.map(f)

  // Esempi aggiuntivi.
  val input: Option[Int] = Some(3)
  val plusOne: Int => Int = _ + 1
  val asText: Int => String = _.toString
  val identityLaw = option.map(input)(identity) == input
  val compositionLaw =
    option.map(option.map(input)(plusOne))(asText) == option.map(input)(
      plusOne.andThen(asText)
    )

  // Semantica. L'identità conserva il contenitore; due map equivalgono a un map con funzioni composte, anche su None.
  // Confronto con Java. Java Optional.map illustra il comportamento ma manca un'interfaccia generica su costruttori di tipo.
  // Errori comuni. Un map che scarta sempre Some viola l'identità.
  // Best practice. Verifica entrambe le leggi su casi vuoti e popolati prima di riusare l'istanza genericamente.
  // Esercizi
  // 1. Verifica le leggi con None.
  // 2. Implementa una variante List.
