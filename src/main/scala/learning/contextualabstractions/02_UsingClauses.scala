package learning.contextualabstractions

/** Definizione. Una clausola using dichiara argomenti da risolvere dal
  * contesto. Finalità. Rendere una dipendenza parte della firma e ridurre i
  * passaggi ripetuti. Sintassi. Scrivi (using parametro: Tipo) e passa
  * manualmente con (using valore).
  */
object UsingClauses:
  // Esempio fondamentale. Scrivi (using parametro: Tipo) e passa manualmente con (using valore).
  def sorted[A](xs: List[A])(using order: Ordering[A]): List[A] =
    xs.sorted(using order)

  // Esempi aggiuntivi.
  given Ordering[Int] = Ordering.Int.reverse
  val descending = sorted(List(1, 2))
  val ascending = sorted(List(1, 2))(using Ordering.Int)

  // Semantica. Il compilatore cerca l'argomento se la clausola manca e controlla il tipo se è esplicita.
  // Confronto con Java. Java usa un parametro ordinario passato a ogni chiamata.
  // Errori comuni. Una chiamata senza istanza disponibile viene respinta.
  // Best practice. Passa using esplicitamente quando una scelta locale deve prevalere chiaramente.
  // Esercizi
  // 1. Dichiara due parametri contestuali.
  // 2. Inoltra un argomento con using.
