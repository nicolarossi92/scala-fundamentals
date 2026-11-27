package learning.metaprogramming

/** Definizione. Mirror espone al compilatore la struttura di tipi prodotto e
  * somma. Finalità. Accedere alle componenti strutturali necessarie per
  * derivare operazioni generiche. Sintassi. Richiedi Mirror.ProductOf o
  * Mirror.SumOf con using o summon.
  */
object MirrorExamples:
  // Esempio fondamentale. Richiedi Mirror.ProductOf o Mirror.SumOf con using o summon.
  import scala.deriving.Mirror
  case class Point(x: Int, y: Int)
  val product = summon[Mirror.ProductOf[Point]]

  // Esempi aggiuntivi.
  val reconstructed = product.fromProduct((2, 3))
  enum Signal:
    case Go, Stop
  val sum = summon[Mirror.SumOf[Signal]]
  val ordinal = sum.ordinal(Signal.Stop)

  // Semantica. I tipi membri del Mirror descrivono nomi e componenti a compilazione, mentre fromProduct e ordinal sono metodi invocati a runtime.
  // Confronto con Java. Java può ispezionare record o sottotipi con API di riflessione.
  // Errori comuni. fromProduct riceve un Product generico: arità e tipi errati possono fallire a runtime.
  // Best practice. Richiedi ProductOf o SumOf esplicitamente quando la derivazione dipende da quella forma.
  // Esercizi
  // 1. Ricostruisci Point da un'altra tupla.
  // 2. Aggiungi un caso a Signal e osserva ordinal.
