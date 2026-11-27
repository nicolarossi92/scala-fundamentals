package learning.functionalprogramming

/** Definizione. sequence raccoglie una struttura di valori contestuali in un
  * contesto attorno alla struttura. Finalità. Ricomporre una raccolta solo
  * quando gli esiti interni lo consentono. Sintassi. Specializza a
  * List[Option[A]] => Option[List[A]], equivalente a traverse(identity).
  */
object Sequence:
  // Esempio fondamentale. Specializza a List[Option[A]] => Option[List[A]], equivalente a traverse(identity).
  def sequence[A](items: List[Option[A]]): Option[List[A]] =
    items.foldRight(Option(List.empty[A])) { (item, rest) =>
      item.flatMap(value => rest.map(value :: _))
    }

  // Esempi aggiuntivi.
  val all = sequence(List(Some(1), Some(2)))
  val missing = sequence(List(Some(1), None))
  val empty = sequence(List.empty[Option[Int]])

  // Semantica. Un None rende il risultato None e l'input vuoto produce Some(Nil); l'ordine dei valori presenti è conservato.
  // Confronto con Java. Java non offre un sequence generale per Optional.
  // Errori comuni. flatten scarterebbe gli assenti anziché propagare l'assenza.
  // Best practice. Scegli flatten se vuoi scartare assenze, sequence se devono determinare l'esito complessivo.
  // Esercizi
  // 1. Definisci sequence per Vector.
  // 2. Generalizza a Either conservando il primo errore.
