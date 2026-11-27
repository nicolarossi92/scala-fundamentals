package learning.patternmatching

/** Definizione. Un pattern di tupla controlla e lega componenti per posizione.
  * Finalità. Associare nomi alle posizioni di un gruppo di valori. Sintassi.
  * Usa (pattern1, pattern2) con l'arità desiderata.
  */
object TuplePatterns:
  // Esempio fondamentale. Usa (pattern1, pattern2) con l'arità desiderata.
  val (city, count) = ("Roma", 4)

  // Esempi aggiuntivi.
  def axis(point: (Int, Int)): String = point match
    case (0, 0) => "origine"
    case (0, _) => "verticale"
    case _      => "altro"

  // Semantica. I tipi dei legami provengono dalle componenti statiche della tupla.
  // Confronto con Java. Java usa spesso record per ottenere destrutturazioni analoghe.
  // Errori comuni. Una coppia non si destruttura con un pattern a tre posti.
  // Best practice. Se le posizioni diventano poco chiare, assegna loro nomi in una case class.
  // Esercizi
  // 1. Aggiungi l'asse orizzontale.
  // 2. Destruttura una coppia annidata.
