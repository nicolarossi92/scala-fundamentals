package learning.functions

/** Definizione. Un metodo può raggruppare i parametri in più liste. Finalità.
  * Distinguere gruppi di argomenti con ruoli diversi. Sintassi. Dichiara e
  * invoca una coppia di parentesi per lista.
  */
object MultipleParameterLists {
  // Esempio fondamentale. Dichiara e invoca una coppia di parentesi per lista.
  def scale(n: Int)(factor: Int): Int = n * factor
  val scaled = scale(3)(4)

  // Esempi aggiuntivi. Distinguere gruppi di argomenti con ruoli diversi.
  def applyTo[A](value: A)(f: A => A): A = f(value)
  val shifted = applyTo(3)(_ + 1)

  // Semantica. I tipi della prima lista guidano l'inferenza nella seconda.
  // Confronto con Java. Java usa una sola lista per metodo.
  // Errori comuni. scale(3, 4) non corrisponde alla firma.
  // Best practice. Metti il dato che guida l'inferenza prima del callback.
  // Esercizi
  // 1. Inverti le liste di scale.
  // 2. Invoca applyTo su String.
}
