package learning.functions

/** Definizione. Una closure cattura definizioni del proprio ambiente lessicale.
  * Finalità. Costruire funzioni specializzate che ricordano dati locali.
  * Sintassi. Restituisci una lambda che usa parametri o variabili esterne al
  * corpo.
  */
object Closures {
  // Esempio fondamentale. Restituisci una lambda che usa parametri o variabili esterne al corpo.
  def offset(delta: Int): Int => Int = n => n + delta

  // Esempi aggiuntivi. Costruire funzioni specializzate che ricordano dati locali.
  def counter(): () => Int =
    var total = 0
    () => { total += 1; total }

  // Semantica. Una var catturata è condivisa fra le closure che catturano la stessa dichiarazione.
  // Confronto con Java. Java ammette cattura di locali final o effettivamente final.
  // Errori comuni. Creare un nuovo counter non fa avanzare quello precedente.
  // Best practice. Cattura valori immutabili se non serve stato tra invocazioni.
  // Esercizi
  // 1. Alterna due contatori.
  // 2. Cattura un prefisso in una lambda.
}
