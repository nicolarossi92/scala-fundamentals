package learning.collections

/** Definizione. Seq rappresenta una sequenza ordinata con posizioni. Finalità.
  * Programmare contro un'interfaccia sequenziale comune. Sintassi. Accetta
  * Seq[A] quando non richiedi un'implementazione specifica.
  */
object SeqExamples:
  // Esempio fondamentale. Accetta Seq[A] quando non richiedi un'implementazione specifica.
  def first[A](values: Seq[A]): Option[A] = values.headOption

  // Esempi aggiuntivi.
  val fromList = first(List(1, 2))
  val fromVector = first(Vector("a", "b"))

  // Semantica. Seq senza qualificatore indica normalmente scala.collection.immutable.Seq.
  // Confronto con Java. List in Java rappresenta un ordine ma offre anche operazioni mutanti facoltative.
  // Errori comuni. L'interfaccia Seq non promette accesso rapido per indice.
  // Best practice. Richiedi IndexedSeq se la strategia dipende davvero dall'accesso efficiente per indice.
  // Esercizi
  // 1. Accetta Seq di tuple.
  // 2. Confronta Seq vuota e non vuota.
