package learning.functions

/** Definizione. La composizione concatena l'uscita di una funzione con
  * l'ingresso di un'altra. Finalità. Collegare trasformazioni riutilizzabili.
  * Sintassi. f.andThen(g) applica prima f, come g.compose(f).
  */
object FunctionComposition {
  // Esempio fondamentale. f.andThen(g) applica prima f, come g.compose(f).
  val trim: String => String = _.trim
  val length: String => Int = _.length
  val trimmedLength = trim.andThen(length)

  // Esempi aggiuntivi. Collegare trasformazioni riutilizzabili.
  val equivalent = length.compose(trim)
  val isNonEmpty = equivalent.andThen(_ > 0)

  // Semantica. I tipi intermedi devono essere compatibili e il lavoro avviene all'invocazione.
  // Confronto con Java. Java Function offre compose e andThen.
  // Errori comuni. trim.compose(length) consegna un Int a trim.
  // Best practice. Usa andThen per scrivere i passaggi nell'ordine di esecuzione.
  // Esercizi
  // 1. Aggiungi una conversione finale.
  // 2. Riscrivi la composizione con una lambda.
}
