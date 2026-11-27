package learning.contextualabstractions

/** Definizione. Gli import given selezionano valori destinati alla risoluzione
  * contestuale. Finalità. Controllare quali comportamenti impliciti rendere
  * disponibili nello scope. Sintassi. Scrivi import Oggetto.given o un
  * selettore given Tipo.
  */
object GivenImports:
  // Esempio fondamentale. Scrivi import Oggetto.given o un selettore given Tipo.
  object Defaults:
    given descending: Ordering[Int] = Ordering.Int.reverse
  def ordered(xs: List[Int]): List[Int] =
    import Defaults.given
    xs.sorted

  // Esempi aggiuntivi.
  def selected(xs: List[Int]): List[Int] =
    import Defaults.{given Ordering[Int]}
    xs.sorted

  // Semantica. Un wildcard * ordinario non importa le given non nominate dal selettore.
  // Confronto con Java. Gli import statici Java selezionano nomi, senza attivare ricerca contestuale.
  // Errori comuni. import Defaults.* non attiva questa Ordering, quindi sorted può usare quella standard.
  // Best practice. Importa per tipo quando una sorgente offre più given e te ne serve una sola.
  // Esercizi
  // 1. Importa descending per nome.
  // 2. Aggiungi una seconda istanza con tipo diverso.
