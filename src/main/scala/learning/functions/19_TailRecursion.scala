package learning.functions

/** Definizione. Una chiamata in coda restituisce direttamente il proprio
  * risultato. Finalità. Eseguire una ricorsione diretta in spazio stack
  * costante. Sintassi. Usa @tailrec per verificare la trasformazione in ciclo.
  */
object TailRecursion {
  // Esempio fondamentale. Usa @tailrec per verificare la trasformazione in ciclo.
  @scala.annotation.tailrec
  def down(n: Int): Int = if n <= 0 then 0 else down(n - 1)

  // Esempi aggiuntivi. Eseguire una ricorsione diretta in spazio stack costante.
  def sum(xs: List[Int]): Int =
    @scala.annotation.tailrec
    def loop(rest: List[Int], total: Int): Int = rest match {
      case Nil          => total
      case head :: tail => loop(tail, total + head)
    }
    loop(xs, 0)

  // Semantica. La ricorsione diretta verificata qui usa spazio stack costante.
  // Confronto con Java. Java non offre un'annotazione equivalente nel linguaggio.
  // Errori comuni. 1 + down(n - 1) lascia lavoro in sospeso ed è respinto sotto tailrec.
  // Best practice. Usa tailrec quando dipendi dall'ottimizzazione.
  // Esercizi
  // 1. Calcola la lunghezza con accumulatore.
  // 2. Trasforma il prodotto ricorsivo in ricorsione in coda.
}
