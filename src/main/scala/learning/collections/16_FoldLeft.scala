package learning.collections

/** Definizione. foldLeft accumula da sinistra a partire da un valore iniziale.
  * Finalità. Calcolare un aggregato o costruire uno stato da sinistra.
  * Sintassi. Usa foldLeft(iniziale)((accumulatore, elemento) => risultato).
  */
object FoldLeft:
  // Esempio fondamentale. Usa foldLeft(iniziale)((accumulatore, elemento) => risultato).
  val sum = List(1, 2, 3).foldLeft(0)(_ + _)

  // Esempi aggiuntivi.
  val rendered = List(1, 2).foldLeft("inizio")((text, n) => s"$text:$n")

  // Semantica. Il tipo dell'accumulatore può differire da quello degli elementi.
  // Confronto con Java. Stream.reduce sequenziale rappresenta molte aggregazioni simili ma i vincoli cambiano con la parallelizzazione.
  // Errori comuni. Con un'operazione non associativa l'ordine cambia il risultato.
  // Best practice. Scegli un seme che abbia un risultato sensato anche con input vuoto.
  // Esercizi
  // 1. Calcola il prodotto con base uno.
  // 2. Conta le parole di lunghezza maggiore di due.
