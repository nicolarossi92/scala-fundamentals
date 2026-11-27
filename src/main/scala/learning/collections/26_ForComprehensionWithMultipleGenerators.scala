package learning.collections

/** Definizione. Più generatori visitano le combinazioni e possono usare i
  * valori precedenti. Finalità. Legare ciascun passo ai valori del passo
  * precedente. Sintassi. Scrivi una riga per generatore prima di yield.
  */
object ForComprehensionWithMultipleGenerators:
  // Esempio fondamentale. Scrivi una riga per generatore prima di yield.
  val pairs = for
    n <- List(1, 2)
    m <- List(n, n + 1)
  yield (n, m)

  // Esempi aggiuntivi.
  val expanded = List(1, 2).flatMap(n => List(n, n + 1).map(m => (n, m)))
  def show(): Unit =
    for
      n <- List(1, 2)
      m <- List(n, n + 1)
    do println(m)

  def visit(): Unit = List(1, 2).foreach(n => List(n, n + 1).foreach(println))

  // Semantica. Con yield i generatori esterni usano flatMap e l'ultimo map, con do si annidano chiamate a foreach.
  // Confronto con Java. Java esprime l'attraversamento con loop annidati.
  // Errori comuni. Due generatori indipendenti non accoppiano elementi per indice.
  // Best practice. Usa zip se vuoi invece accoppiare elementi per posizione.
  // Esercizi
  // 1. Scrivi un prodotto cartesiano.
  // 2. Aggiungi un terzo generatore a show e aggiornane la traduzione.
