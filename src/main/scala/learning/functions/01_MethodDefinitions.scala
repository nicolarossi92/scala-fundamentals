package learning.functions

/** Definizione. Un metodo associa un nome a un calcolo invocabile. Finalità.
  * Dare un contratto riutilizzabile a un calcolo. Sintassi. Scrivi def nome(x:
  * Tipo): Risultato = corpo.
  */
object MethodDefinitions {
  // Esempio fondamentale. Scrivi def nome(x: Tipo): Risultato = corpo.
  def square(n: Int): Int = n * n

  // Esempi aggiuntivi. Dare un contratto riutilizzabile a un calcolo.
  def sumOfSquares(a: Int, b: Int): Int = square(a) + square(b)

  // Semantica. Ogni invocazione esegue il corpo con i propri argomenti.
  // Confronto con Java. Java colloca i metodi in tipi nominali, Scala ammette anche def locali.
  // Errori comuni. La ricorsione richiede un tipo di ritorno esplicito.
  // Best practice. Annota il risultato dei metodi pubblici per stabilizzare la firma.
  // Esercizi
  // 1. Definisci il cubo.
  // 2. Estrai una def locale.
}
