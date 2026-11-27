package learning.collections

/** Definizione. map trasforma ciascun elemento mediante una funzione. Finalità.
  * Proiettare gli elementi in una nuova forma mantenendo una corrispondenza uno
  * a uno. Sintassi. Usa raccolta.map(funzione).
  */
object MapOperation:
  // Esempio fondamentale. Usa raccolta.map(funzione).
  val doubled = List(1, 2).map(_ * 2)

  // Esempi aggiuntivi.
  val lengths: Vector[Int] = Vector("ciao", "a").map(_.length)

  // Semantica. Su queste sequenze eager la funzione viene applicata a ogni elemento mantenendo l'ordine.
  // Confronto con Java. Java Stream.map è un'operazione intermedia pigra.
  // Errori comuni. Usare map per stampare costruisce una raccolta Unit poco informativa.
  // Best practice. Usa foreach per gli effetti e map quando il risultato della trasformazione serve.
  // Esercizi
  // 1. Trasforma parole in maiuscolo.
  // 2. Mappa numeri a coppie.
