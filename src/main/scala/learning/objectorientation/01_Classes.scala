package learning.objectorientation

/** Definizione. Una classe definisce un tipo e il comportamento delle istanze.
  * Finalità. Riunire stato e operazioni che condividono un invariante.
  * Sintassi. Dichiara class Nome e istanzia con new.
  */
object Classes:
  // Esempio fondamentale. Dichiara class Nome e istanzia con new.
  class Counter(val value: Int)
  val first = new Counter(2)

  // Esempi aggiuntivi.
  class Box(val width: Int, val height: Int):
    def area: Int = width * height
  val area = new Box(2, 3).area

  // Semantica. Ogni istanza ha i propri campi.
  // Confronto con Java. La struttura è analoga a class in Java.
  // Errori comuni. Omettere val può rendere un parametro inaccessibile ai chiamanti.
  // Best practice. Se le istanze descrivono soltanto dati, confronta la firma con quella di una case class.
  // Esercizi
  // 1. Aggiungi un metodo a Counter.
  // 2. Crea due Box diverse.
