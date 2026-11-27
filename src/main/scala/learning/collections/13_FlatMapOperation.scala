package learning.collections

/** Definizione. flatMap trasforma ciascun elemento in una raccolta e concatena
  * i risultati. Finalità. Espandere o eliminare elementi in una trasformazione
  * che produce più risultati. Sintassi. Passa a flatMap una funzione che
  * restituisce elementi attraversabili.
  */
object FlatMapOperation:
  // Esempio fondamentale. Passa a flatMap una funzione che restituisce elementi attraversabili.
  val values = List(1, 2).flatMap(n => List(n, -n))

  // Esempi aggiuntivi.
  val words = List("a b", "", "c").flatMap(_.split(" ").filter(_.nonEmpty))

  // Semantica. Un elemento in ingresso può produrre zero, uno o più elementi in uscita.
  // Confronto con Java. Java Stream.flatMap accetta una funzione che restituisce stream.
  // Errori comuni. map produrrebbe raccolte annidate.
  // Best practice. Scegli map se ogni ingresso deve produrre esattamente un elemento.
  // Esercizi
  // 1. Scarta numeri negativi con una lista vuota.
  // 2. Espandi ciascun valore in tre copie.
