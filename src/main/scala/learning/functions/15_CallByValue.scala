package learning.functions

/** Definizione. Un argomento per valore è calcolato prima di entrare nel
  * metodo. Finalità. Condividere il risultato della valutazione tra più accessi
  * nel metodo. Sintassi. Dichiara il parametro come nome: Tipo.
  */
object CallByValue {
  // Esempio fondamentale. Dichiara il parametro come nome: Tipo.
  def twice(n: Int): Int = n + n

  // Esempi aggiuntivi. Condividere il risultato della valutazione tra più accessi nel metodo.
  def demo(): (Int, Int) =
    var calls = 0
    val result = twice({ calls += 1; 10 })
    (result, calls) // (20, 1).

  // Semantica. L'argomento viene valutato anche se inutilizzato nel corpo.
  // Confronto con Java. Java usa il passaggio per valore anche per riferimenti.
  // Errori comuni. Ignorare un parametro non impedisce gli effetti dell'argomento.
  // Best practice. Usa il passaggio per valore per argomenti ordinari.
  // Esercizi
  // 1. Fai ignorare n a twice.
  // 2. Passa un'espressione che lancia un'eccezione.
}
