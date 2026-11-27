package learning.contextualabstractions

/** Definizione. Una type class definisce operazioni per un tipo senza
  * modificarne la gerarchia. Finalità. Definire comportamento parametrico
  * indipendente dalla gerarchia dei dati. Sintassi. Dichiara trait
  * Operazioni[A] e richiedi un'istanza con using.
  */
object TypeClasses:
  // Esempio fondamentale. Dichiara trait Operazioni[A] e richiedi un'istanza con using.
  trait Size[A]:
    def size(value: A): Int
  given Size[String] with
    def size(value: String): Int = value.length

  // Esempi aggiuntivi.
  def isEmpty[A](value: A)(using size: Size[A]): Boolean = size.size(value) == 0
  val empty = isEmpty("")

  // Semantica. Il compilatore risolve l'istanza per A e il metodo la usa come argomento ordinario.
  // Confronto con Java. Java può usare strategie generiche esplicite con una struttura simile.
  // Errori comuni. Aggiungere un metodo a Size richiede adeguare le istanze.
  // Best practice. Separa l'interfaccia della type class, le istanze e le operazioni che le consumano.
  // Esercizi
  // 1. Implementa Size[List[Int]].
  // 2. Rendi disponibile size mediante extension.
