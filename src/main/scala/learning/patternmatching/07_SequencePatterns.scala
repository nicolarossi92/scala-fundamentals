package learning.patternmatching

/** Definizione. I pattern di sequenza descrivono forma e lunghezza dei dati.
  * Finalità. Riconoscere prefissi e decomporre liste in modo sicuro. Sintassi.
  * Usa head :: tail per List e rest* per il suffisso in un estrattore
  * variadico.
  */
object SequencePatterns:
  // Esempio fondamentale. Usa head :: tail per List e rest* per il suffisso in un estrattore variadico.
  def first(xs: List[Int]): Option[Int] = xs match
    case head :: _ => Some(head)
    case Nil       => None

  // Esempi aggiuntivi.
  def rest(xs: Seq[Int]): Seq[Int] = xs match
    case Seq(_, second, tail*) => second +: tail
    case _                     => Seq.empty

  // Semantica. Una forma a lunghezza esatta richiede il numero corrispondente di elementi.
  // Confronto con Java. Java usa in genere controlli espliciti per sequenze generiche.
  // Errori comuni. List(a, b) non corrisponde a una lista di tre elementi.
  // Best practice. Preferisci :: per testa e coda di List e non materializzare un suffisso quando non serve.
  // Esercizi
  // 1. Riconosci una lista di un solo elemento.
  // 2. Usa un prefisso letterale.
