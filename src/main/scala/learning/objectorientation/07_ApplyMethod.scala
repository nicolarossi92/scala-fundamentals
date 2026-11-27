package learning.objectorientation

/** Definizione. apply permette la chiamata di un valore come funzione.
  * Finalità. Esporre una costruzione o un comportamento naturalmente
  * invocabile. Sintassi. Dichiara def apply e usa ricevitore(argomenti).
  */
object ApplyMethod:
  // Esempio fondamentale. Dichiara def apply e usa ricevitore(argomenti).
  object DoubleValue:
    def apply(n: Int): Int = n * 2
  val doubled = DoubleValue(3)

  // Esempi aggiuntivi.
  class Scale(factor: Int):
    def apply(n: Int): Int = n * factor
  val scaled = new Scale(4).apply(3)

  // Semantica. La chiamata senza punto viene risolta come apply sul ricevitore.
  // Confronto con Java. Java usa un metodo esplicito quale applyAsInt.
  // Errori comuni. Un membro con nome call non abilita la sintassi di invocazione.
  // Best practice. Scegli apply quando l'invocazione è l'operazione principale del ricevitore.
  // Esercizi
  // 1. Invoca Scale con parentesi direttamente.
  // 2. Scrivi apply con due parametri.
