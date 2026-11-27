package learning.functions

/** Definizione. Un valore funzione rappresenta un comportamento memorizzabile.
  * Finalità. Conservare e trasferire un comportamento. Sintassi. Usa A => B per
  * il tipo della funzione.
  */
object FunctionValues {
  // Esempio fondamentale. Usa A => B per il tipo della funzione.
  val double: Int => Int = n => n * 2

  // Esempi aggiuntivi. Conservare e trasferire un comportamento.
  val steps: List[Int => Int] = List(double, n => n + 1)
  val result = steps(1)(5)

  // Semantica. La chiamata a un valore funzione usa apply.
  // Confronto con Java. Java rappresenta funzioni con interfacce funzionali.
  // Errori comuni. Int => Int e () => Int hanno diversa arità.
  // Best practice. Usa nomi che descrivano la trasformazione memorizzata.
  // Esercizi
  // 1. Crea String => Boolean.
  // 2. Memorizza due funzioni in una lista.
}
