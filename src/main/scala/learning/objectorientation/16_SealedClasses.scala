package learning.objectorientation

/** Definizione. Una classe sealed limita le sottoclassi dirette allo stesso
  * file. Finalità. Rendere controllabile la copertura di una gerarchia centrata
  * su una classe base. Sintassi. Premetti sealed e usa final sui casi foglia
  * quando opportuno.
  */
object SealedClasses:
  // Esempio fondamentale. Premetti sealed e usa final sui casi foglia quando opportuno.
  sealed abstract class Result
  final case class Found(value: Int) extends Result
  case object Missing extends Result

  // Esempi aggiuntivi.
  def read(result: Result): Int = result match
    case Found(value) => value
    case Missing      => 0

  // Semantica. Il compilatore usa il vincolo per controllare l'esaustività.
  // Confronto con Java. Java limita i sottotipi tramite sealed e permits.
  // Errori comuni. Una sottoclasse diretta in altro file viene rifiutata.
  // Best practice. Rendi final i casi foglia quando la famiglia deve rimanere chiusa.
  // Esercizi
  // 1. Aggiungi un caso.
  // 2. Rimuovi un ramo e osserva il diagnostico.
