package learning.fundamentals

/** Definizione. Scala espone tipi numerici, Boolean, Char e String. Finalità.
  * Esprimere dati e operazioni con tipi statici. Sintassi. L crea un Long, F un
  * Float e gli apici singoli delimitano un Char.
  */
object BasicTypes {
  // Esempio fondamentale. L crea un Long, F un Float e gli apici singoli delimitano un Char.
  val distance: Long = 3000000000L

  // Esempi aggiuntivi. Esprimere dati e operazioni con tipi statici.
  val letter: Char = 'A'
  val temperature: Float = 21.5f
  val aboveFreezing: Boolean = temperature > 0

  // Semantica. Sulla JVM molti valori numerici sono primitivi quando la rappresentazione lo consente.
  // Confronto con Java. Int e Boolean corrispondono normalmente a int e boolean nella rappresentazione JVM.
  // Errori comuni. val bad: Int = 3.5 fallisce perché il restringimento richiede una conversione esplicita.
  // Best practice. Scegli il tipo considerando intervallo e precisione.
  // Esercizi
  // 1. Calcola la differenza tra 5 / 2 e 5 / 2.0.
  // 2. Dichiara un carattere e ottieni il suo valore numerico.
}
