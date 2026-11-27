package learning.contextualabstractions

/** Definizione. summon recupera un valore contestuale per tipo. Finalità.
  * Accedere all'istanza risolta per chiamarne i metodi. Sintassi. Scrivi
  * summon[Tipo] in uno scope con evidenza disponibile.
  */
object Summon:
  // Esempio fondamentale. Scrivi summon[Tipo] in uno scope con evidenza disponibile.
  val words = summon[Ordering[String]]

  // Esempi aggiuntivi.
  def min[A: Ordering](a: A, b: A): A = summon[Ordering[A]].min(a, b)
  val selected = min(8, 3)

  // Semantica. La ricerca avviene a compilazione e il valore selezionato viene usato a runtime.
  // Confronto con Java. Java non offre una ricerca contestuale equivalente nel linguaggio.
  // Errori comuni. summon[Int] fallisce se manca una given Int adatta.
  // Best practice. Preferisci usare il parametro nominato se è già presente nella firma.
  // Esercizi
  // 1. Recupera Ordering[Int].
  // 2. Riscrivi min con un parametro nominato.
