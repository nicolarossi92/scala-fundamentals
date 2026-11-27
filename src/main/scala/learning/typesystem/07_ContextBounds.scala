package learning.typesystem

/** Definizione. Un context bound richiede evidenza contestuale per un tipo.
  * Finalità. Chiedere un'operazione esterna, come un ordinamento, senza imporre
  * ereditarietà al dato. Sintassi. Scrivi [A: Ordering] e ottieni l'istanza con
  * summon.
  */
object ContextBounds:
  // Esempio fondamentale. Scrivi [A: Ordering] e ottieni l'istanza con summon.
  def sorted[A: Ordering](xs: List[A]): List[A] = xs.sorted

  // Esempi aggiuntivi.
  def smaller[A: Ordering](a: A, b: A): A = summon[Ordering[A]].min(a, b)
  val first = smaller("b", "a")

  // Semantica. Il compilatore richiede un Ordering[A] risolvibile prima di consentire la chiamata.
  // Confronto con Java. Java può ricevere un Comparator esplicito o limitare A a Comparable.
  // Errori comuni. Un tipo non ordinabile senza istanza impedisce la chiamata.
  // Best practice. Usa using nominato quando devi riutilizzare spesso l'istanza o documentarne il ruolo.
  // Esercizi
  // 1. Ordina per lunghezza con un'istanza locale.
  // 2. Riscrivi sorted con using esplicito.
