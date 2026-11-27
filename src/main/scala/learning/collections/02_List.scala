package learning.collections

/** Definizione. List è una sequenza immutabile concatenata. Finalità. Elaborare
  * sequenze con accesso rapido alla testa. Sintassi. Usa :: per anteporre e Nil
  * per la lista vuota.
  */
object ListExamples:
  // Esempio fondamentale. Usa :: per anteporre e Nil per la lista vuota.
  val numbers = 1 :: 2 :: Nil

  // Esempi aggiuntivi.
  def firstTwo(xs: List[Int]): List[Int] = xs.take(2)
  val sum = numbers.foldLeft(0)(_ + _)

  // Semantica. L'accesso al primo nodo è costante, mentre accedere per indice richiede di percorrere la lista.
  // Confronto con Java. LinkedList Java è mutabile e doppiamente concatenata.
  // Errori comuni. Accodare ripetutamente con :+ può costare tempo quadratico.
  // Best practice. Scegli List per prepend e attraversamento sequenziale, Vector per accessi ripetuti per indice.
  // Esercizi
  // 1. Pattern match su testa e coda.
  // 2. Costruisci una lista anteponendo e invertendo.
