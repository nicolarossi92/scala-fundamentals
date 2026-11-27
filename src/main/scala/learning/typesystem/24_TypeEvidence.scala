package learning.typesystem

/** Definizione. L'evidenza è un valore che prova una relazione statica tra
  * tipi. Finalità. Abilitare un'operazione solo quando il compilatore dimostra
  * una relazione tra tipi. Sintassi. Richiedi un parametro using A =:= B oppure
  * A <:< B.
  */
object TypeEvidence:
  // Esempio fondamentale. Richiedi un parametro using A =:= B oppure A <:< B.
  def widen[A, B](a: A)(using evidence: A <:< B): B = evidence(a)

  // Esempi aggiuntivi.
  def equalType[A, B](a: A)(using evidence: A =:= B): B = evidence(a)
  val text: CharSequence = widen[String, CharSequence]("A")

  // Semantica. Il compilatore può costruire la prova solo per relazioni valide e previene conversioni arbitrarie.
  // Confronto con Java. Java esprime vincoli con bound, senza valori di prova standard analoghi.
  // Errori comuni. widen[Int, String](3) manca di evidenza.
  // Best practice. Chiedi l'evidenza sul metodo che ne ha bisogno, senza restringere inutilmente tutta la classe.
  // Esercizi
  // 1. Prova l'uguaglianza tra due alias.
  // 2. Richiedi una prova solo per uno dei metodi di una classe.
