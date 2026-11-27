package learning.functions

/** Definizione. Una definizione ricorsiva chiama se stessa su un problema
  * ridotto. Finalità. Seguire la struttura induttiva di dati divisibili in
  * parti. Sintassi. Scrivi il caso base e indica il tipo di ritorno.
  */
object Recursion {
  // Esempio fondamentale. Scrivi il caso base e indica il tipo di ritorno.
  def sum(xs: List[Int]): Int = xs match {
    case Nil          => 0
    case head :: tail => head + sum(tail)
  }

  // Esempi aggiuntivi. Seguire la struttura induttiva di dati divisibili in parti.
  def powerOfTwo(n: Int): Int = if n <= 0 then 1 else 2 * powerOfTwo(n - 1)

  // Semantica. Le operazioni in sospeso mantengono i frame sullo stack.
  // Confronto con Java. La ricorsione ordinaria Java usa lo stesso meccanismo JVM.
  // Errori comuni. Un passo che non riduce il problema può non terminare.
  // Best practice. Verifica il caso base e la profondità attesa.
  // Esercizi
  // 1. Scrivi il prodotto ricorsivo.
  // 2. Aggiungi un caso per input negativi in powerOfTwo.
}
