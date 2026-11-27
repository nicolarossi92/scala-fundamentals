package learning.functions

/** Definizione. Il currying trasforma una funzione multiargomento in funzioni
  * unarie annidate. Finalità. Trasformare una funzione multiargomento in stadi
  * riusabili. Sintassi. Passa da (A, B) => C ad A => B => C con curried.
  */
object Currying {
  // Esempio fondamentale. Passa da (A, B) => C ad A => B => C con curried.
  val add: (Int, Int) => Int = (a, b) => a + b
  val curried: Int => Int => Int = add.curried

  // Esempi aggiuntivi. Trasformare una funzione multiargomento in stadi riusabili.
  val addFive = curried(5)
  val result = addFive(8)

  // Semantica. La prima funzione restituisce una funzione che può catturarne l'argomento.
  // Confronto con Java. Java può annidare più Function generiche.
  // Errori comuni. curried(5, 8) fornisce troppi argomenti alla prima funzione.
  // Best practice. Usa la forma curried quando fissare i primi argomenti serve davvero.
  // Esercizi
  // 1. Scrivi due lambda annidate.
  // 2. Fissa il primo operando di una moltiplicazione.
}
