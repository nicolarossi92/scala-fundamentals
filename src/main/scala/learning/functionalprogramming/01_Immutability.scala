package learning.functionalprogramming

/** Definizione. Un valore immutabile mantiene il contenuto dopo la costruzione.
  * Finalità. Ragionare su versioni successive di un dato senza invalidare
  * quelle precedenti. Sintassi. Usa case class con componenti immutabili e copy
  * per ottenere una variante.
  */
object Immutability:
  // Esempio fondamentale. Usa case class con componenti immutabili e copy per ottenere una variante.
  case class Point(x: Int, y: Int)
  val original = Point(1, 2)
  val moved = original.copy(x = 4)

  // Esempi aggiuntivi.
  val history = Vector(original, moved)
  val coordinates = history.map(_.x)

  // Semantica. Le istanze precedenti rimangono riutilizzabili, anche se la struttura interna può condividere dati.
  // Confronto con Java. Java usa record con componenti immutabili o copie difensive.
  // Errori comuni. Un campo riferito a un Array consente modifiche anche in una case class.
  // Best practice. Verifica anche l'immutabilità delle componenti annidate.
  // Esercizi
  // 1. Modella un rettangolo immutabile.
  // 2. Salva tre versioni dello stesso punto.
