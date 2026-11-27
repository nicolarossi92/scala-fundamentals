package learning.metaprogramming

/** Definizione. Un parametro inline consente la sostituzione dell'espressione
  * dell'argomento nel codice espanso. Finalità. Consentire calcoli statici o
  * riuso del codice dell'argomento nell'espansione. Sintassi. Scrivi inline
  * davanti al nome del parametro di un inline def.
  */
object InlineParameters:
  // Esempio fondamentale. Scrivi inline davanti al nome del parametro di un inline def.
  inline def positive(inline n: Int): Boolean = n > 0
  val yes = positive(3)

  // Esempi aggiuntivi.
  inline def twice(inline n: Int): Int = n + n
  def demo(): Int =
    var calls = 0
    twice({ calls += 1; calls }) // 1 + 2.

  // Semantica. L'espansione può duplicare l'espressione e quindi gli effetti a runtime; inline non richiede da solo un letterale.
  // Confronto con Java. Java passa valori già valutati ai parametri di metodi ordinari.
  // Errori comuni. Assumere che twice valuti sempre n una sola volta è errato.
  // Best practice. Evita di usare più volte un parametro inline se il chiamante potrebbe produrre effetti.
  // Esercizi
  // 1. Riscrivi twice con parametro ordinario.
  // 2. Usa un parametro inline una volta sola.
