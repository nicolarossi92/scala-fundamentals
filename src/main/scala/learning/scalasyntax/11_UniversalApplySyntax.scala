package learning.scalasyntax

/** Definizione. La costruzione Scala 3 può omettere new in presenza della forma
  * apply generata. Finalità. Mostrare la costruzione concisa di classi e
  * l'effetto dell'inferenza sui costruttori generici. Sintassi. Usa
  * Nome(argomenti) e confrontalo con new Nome(argomenti).
  */
object UniversalApplySyntax:
  // Esempio fondamentale. Usa Nome(argomenti) e confrontalo con new Nome(argomenti).
  class Lamp(val watts: Int)
  val first = Lamp(5)

  // Esempi aggiuntivi.
  val explicit = new Lamp(7)
  class Box[A](val value: A)
  val inferred: Box[String] = Box("A")

  // Semantica. Il compilatore risolve la forma sintetica sui costruttori disponibili, mentre la forma con new seleziona esplicitamente un costruttore.
  // Confronto con Java. Java usa new o un metodo factory esplicito.
  // Errori comuni. Un apply personalizzato nel companion può cambiare la risoluzione della forma senza new.
  // Best practice. Usa new quando la distinzione da una factory omonima è rilevante per chi legge.
  // Esercizi
  // 1. Definisci un altro costruttore di Lamp.
  // 2. Prova Box con un argomento di tipo esplicito.
