package learning.metaprogramming

/** Definizione. Un metodo inline viene espanso dal compilatore nel punto di
  * chiamata. Finalità. Abilitare espansione verificata e operazioni dipendenti
  * dalla chiamata. Sintassi. Scrivi inline def e usa il metodo con argomenti
  * normali.
  */
object Inline:
  // Esempio fondamentale. Scrivi inline def e usa il metodo con argomenti normali.
  inline def square(n: Int): Int = n * n
  val nine = square(3)

  // Esempi aggiuntivi.
  inline def twice(n: Int): Int = n + n
  def doubled(raw: String): Int = twice(raw.toInt)

  // Semantica. L'espansione è statica, ma raw.toInt viene calcolato a runtime. Un parametro ordinario per valore conserva la valutazione singola.
  // Confronto con Java. L'inlining del JIT Java è una decisione di ottimizzazione a runtime.
  // Errori comuni. Inline non implica che ogni argomento sia una costante.
  // Best practice. Usa inline quando serve una proprietà a compilazione e mantieni piccolo il corpo da espandere.
  // Esercizi
  // 1. Espandi un metodo con una condizione.
  // 2. Confronta un parametro per valore con inline.
