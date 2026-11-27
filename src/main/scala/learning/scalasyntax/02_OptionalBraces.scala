package learning.scalasyntax

/** Definizione. Scala 3 consente forme con e senza graffe per molti blocchi.
  * Finalità. Mantenere leggibili le definizioni senza perdere la possibilità di
  * delimitare blocchi espliciti. Sintassi. Confronta un corpo tra graffe con
  * quello aperto da un delimitatore e dall'indentazione.
  */
object OptionalBraces:
  // Esempio fondamentale. Confronta un corpo tra graffe con quello aperto da un delimitatore e dall'indentazione.
  def braced(value: Int): Int = {
    val next = value + 1
    next * 2
  }

  // Esempi aggiuntivi.
  def indented(value: Int): Int =
    val next = value + 1
    next * 2
  val equivalent = braced(4) == indented(4)

  // Semantica. Entrambe le forme danno la stessa struttura semantica in questo caso.
  // Confronto con Java. In Java le graffe delimitano i corpi di metodi e classi.
  // Errori comuni. Rimuovere le graffe senza correggere l'indentazione può spezzare il blocco.
  // Best practice. Segui lo stile del file e conserva le graffe dove chiariscono confini complessi.
  // Esercizi
  // 1. Riscrivi un match in entrambe le forme.
  // 2. Converti il corpo di un object in forma indentata.
