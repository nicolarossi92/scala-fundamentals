package learning.functionalprogramming

/** Definizione. Un semigruppo combina due elementi dello stesso tipo con
  * un'operazione associativa. Finalità. Combinare dati aggregabili in
  * raggruppamenti diversi. Sintassi. Definisci combine(a, b) e controlla il
  * raggruppamento su esempi.
  */
object Semigroup:
  // Esempio fondamentale. Definisci combine(a, b) e controlla il raggruppamento su esempi.
  trait Semigroup[A]:
    def combine(left: A, right: A): A
  val concat: Semigroup[String] = (a, b) => a + b

  // Esempi aggiuntivi.
  val groupedLeft = concat.combine(concat.combine("a", "b"), "c")
  val groupedRight = concat.combine("a", concat.combine("b", "c"))
  val associative = groupedLeft == groupedRight

  // Semantica. L'associatività permette di ricomporre gruppi senza cambiare il risultato, senza richiedere commutatività.
  // Confronto con Java. Java BinaryOperator descrive la firma ma non la legge.
  // Errori comuni. La sottrazione non è associativa.
  // Best practice. Verifica l'associatività prima di usare la combinazione su segmenti.
  // Esercizi
  // 1. Implementa il massimo su Int.
  // 2. Trova un controesempio per la sottrazione.
