package learning.contextualabstractions

/** Definizione. Una given fornisce un valore che il compilatore può risolvere
  * dal tipo richiesto. Finalità. Associare un comportamento predefinito a un
  * tipo richiesto da più chiamate. Sintassi. Dichiara given nome: Tipo = valore
  * oppure usa with per implementare un trait.
  */
object GivenInstances:
  // Esempio fondamentale. Dichiara given nome: Tipo = valore oppure usa with per implementare un trait.
  given reverse: Ordering[Int] = Ordering.Int.reverse

  // Esempi aggiuntivi.
  val sorted = List(2, 1, 3).sorted
  val same = List(2, 1, 3).sorted(using reverse)

  // Semantica. La ricerca considera lo scope e il tipo richiesto; la chiamata passa poi l'istanza come argomento.
  // Confronto con Java. Java passa esplicitamente un Comparator.
  // Errori comuni. Più istanze altrettanto adatte possono rendere la ricerca ambigua.
  // Best practice. Tieni una sola istanza predefinita per ciascun contratto e usa argomenti espliciti per le variazioni locali.
  // Esercizi
  // 1. Ordina in senso crescente con un argomento esplicito.
  // 2. Sposta la given in un altro object.
