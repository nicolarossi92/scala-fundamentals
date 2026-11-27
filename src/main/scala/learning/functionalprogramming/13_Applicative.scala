package learning.functionalprogramming

/** Definizione. Un Applicative permette di applicare funzioni contenute in un
  * contesto a valori dello stesso contesto. Finalità. Combinare calcoli
  * contestuali la cui struttura non dipende dagli esiti intermedi. Sintassi.
  * Definisci pure e ap e deriva map come ap(pure(f))(fa).
  */
object Applicative:
  // Esempio fondamentale. Definisci pure e ap e deriva map come ap(pure(f))(fa).
  trait Applicative[F[_]]:
    def pure[A](a: A): F[A]
    def ap[A, B](ff: F[A => B])(fa: F[A]): F[B]
    def map[A, B](fa: F[A])(f: A => B): F[B] = ap(pure(f))(fa)
  val option: Applicative[Option] = new Applicative[Option]:
    def pure[A](a: A): Option[A] = Some(a)
    def ap[A, B](ff: Option[A => B])(fa: Option[A]): Option[B] =
      ff.flatMap(f => fa.map(f))

  // Esempi aggiuntivi.
  import option.*
  val f: Int => Int = _ + 2
  val g: Int => Int = _ * 3
  val u = pure(f)
  val v = pure(g)
  val w = pure(4)
  val compose: (Int => Int) => (Int => Int) => Int => Int = a =>
    b => a.compose(b)
  val identityLaw = ap(pure(identity[Int]))(w) == w
  val homomorphism = ap(pure(f))(pure(4)) == pure(f(4))
  val interchange = ap(u)(pure(4)) == ap(pure((h: Int => Int) => h(4)))(u)
  val composition = ap(ap(ap(pure(compose))(u))(v))(w) == ap(u)(ap(v)(w))

  // Semantica. Identità preserva w, omomorfismo preserva l'applicazione pura, interscambio sposta l'argomento puro e composizione raggruppa le applicazioni compatibilmente.
  // Confronto con Java. Java Optional può simulare ap, senza un'astrazione standard sui costruttori F.
  // Errori comuni. Un pure che restituisce sempre None viola l'identità per Some.
  // Best practice. Usa un applicative quando la forma del passo successivo è indipendente dal valore precedente.
  // Esercizi
  // 1. Prova l'interscambio con u assente.
  // 2. Combina due Option[Int] in una somma.
