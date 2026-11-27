package learning.functionalprogramming

/** Definizione. Un monoide è un semigruppo con elemento neutro sinistro e
  * destro. Finalità. Aggregare anche input vuoti preservando le leggi della
  * combinazione. Sintassi. Definisci empty e combine, poi usa empty come seme
  * di un fold.
  */
object Monoid:
  // Esempio fondamentale. Definisci empty e combine, poi usa empty come seme di un fold.
  trait Monoid[A]:
    def empty: A
    def combine(a: A, b: A): A
  val sum: Monoid[Int] = new Monoid[Int]:
    val empty = 0
    def combine(a: Int, b: Int): Int = a + b

  // Esempi aggiuntivi.
  def combineAll[A](xs: List[A], monoid: Monoid[A]): A =
    xs.foldLeft(monoid.empty)(monoid.combine)
  val total = combineAll(List(1, 2, 3), sum)
  val identityLaw =
    sum.combine(sum.empty, 4) == 4 && sum.combine(4, sum.empty) == 4

  // Semantica. Il neutro fornisce un risultato agli input vuoti e l'associatività consente di aggregare segmenti.
  // Confronto con Java. Stream.reduce con identità usa vincoli algebrici analoghi.
  // Errori comuni. Uno come identità per la somma altera ogni aggregazione.
  // Best practice. Scegli l'identità relativa all'operazione concreta che intendi usare.
  // Esercizi
  // 1. Implementa il prodotto.
  // 2. Raggruppa una lista di liste con un monoide.
