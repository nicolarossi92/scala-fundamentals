package learning.functions

/** Definizione. Un argomento per nome viene valutato a ogni accesso. Finalità.
  * Rinviare calcoli evitabili, come fallback e rami condizionali. Sintassi.
  * Dichiara il parametro come nome: => Tipo.
  */
object CallByName {
  // Esempio fondamentale. Dichiara il parametro come nome: => Tipo.
  def choose(flag: Boolean)(n: => Int): Int = if flag then n else 0

  // Esempi aggiuntivi. Rinviare calcoli evitabili, come fallback e rami condizionali.
  def twice(n: => Int): Int = n + n
  def demo(): Int =
    var calls = 0
    twice({ calls += 1; calls }) // 1 + 2.

  // Semantica. Se il corpo non accede al parametro, l'argomento non viene valutato.
  // Confronto con Java. Java può ottenere un effetto analogo con Supplier.get.
  // Errori comuni. Un parametro per nome non memorizza il risultato automaticamente.
  // Best practice. Usa un lazy val se l'argomento differito va calcolato al massimo una volta.
  // Esercizi
  // 1. Passa un'eccezione a choose(false).
  // 2. Memorizza n con lazy val.
}
