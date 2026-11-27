package learning.collections

/** Definizione. Il desugaring traduce for in combinazioni di metodi sul tipo
  * del generatore. Finalità. Prevedere il comportamento della sintassi for sul
  * tipo concreto usato. Sintassi. Riconosci map, flatMap, withFilter e foreach
  * secondo generatori, guardie e clausola finale.
  */
object ForComprehensionDesugaring:
  // Esempio fondamentale. Riconosci map, flatMap, withFilter e foreach secondo generatori, guardie e clausola finale.
  val points = for
    x <- List(1, 2)
    y <- List(1, 2) if x != y
  yield (x, y)

  // Esempi aggiuntivi.
  val expanded =
    List(1, 2).flatMap(x => List(1, 2).withFilter(y => x != y).map(y => (x, y)))
  def show(): Unit =
    for
      x <- List(1, 2)
      y <- List(1, 2) if x != y
    do println((x, y))
  def expandedShow(): Unit =
    List(1, 2).foreach(x =>
      List(1, 2).withFilter(y => x != y).foreach(y => println((x, y)))
    )

  // Semantica. L'interfaccia richiesta dipende dalla forma di for; la semantica effettiva è quella dei metodi risolti.
  // Confronto con Java. Java non traduce un loop in map o flatMap.
  // Errori comuni. Assumere la semantica di List per tutti i generatori porta a risultati errati con Option o Future.
  // Best practice. Controlla quali combinatori offre il generatore prima di usare guardie o generatori aggiuntivi.
  // Esercizi
  // 1. Traduci un for con tre generatori.
  // 2. Sostituisci List con Option e confronta la cardinalità.
