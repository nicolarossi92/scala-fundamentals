package learning.functions

/** Definizione. Una funzione di ordine superiore riceve o restituisce funzioni.
  * Finalità. Separare un algoritmo dalla strategia che applica. Sintassi.
  * Dichiara parametri o risultati con =>.
  */
object HigherOrderFunctions {
  // Esempio fondamentale. Dichiara parametri o risultati con =>.
  def twice(n: Int, f: Int => Int): Int = f(f(n))

  // Esempi aggiuntivi. Separare un algoritmo dalla strategia che applica.
  def offset(delta: Int): Int => Int = n => n + delta
  val shifted = twice(10, offset(3))

  // Semantica. La strategia viene invocata dal corpo quando necessario.
  // Confronto con Java. Java usa interfacce funzionali come IntUnaryOperator.
  // Errori comuni. Passare Int a f è un errore di tipo.
  // Best practice. Dai alla strategia un nome che ne chiarisca il ruolo.
  // Esercizi
  // 1. Applica twice con una moltiplicazione.
  // 2. Accetta due strategie distinte.
}
