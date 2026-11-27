package learning.functionalprogramming

/** Definizione. Un tipo prodotto contiene simultaneamente tutte le componenti
  * dichiarate. Finalità. Descrivere le componenti che devono esistere
  * contemporaneamente. Sintassi. Usa una tupla per posizione o una case class
  * per campi nominati.
  */
object ProductTypes:
  // Esempio fondamentale. Usa una tupla per posizione o una case class per campi nominati.
  case class Coordinates(x: Int, y: Int)
  val origin = Coordinates(0, 0)

  // Esempi aggiuntivi.
  case class Segment(from: Coordinates, to: Coordinates)
  def horizontal(segment: Segment): Boolean = segment.from.y == segment.to.y

  // Semantica. Il numero di combinazioni possibili è il prodotto delle cardinalità dei campi, senza ulteriori vincoli.
  // Confronto con Java. I record Java rappresentano prodotti nominali.
  // Errori comuni. Campi Option ammettono assenze che possono violare il modello del dominio.
  // Best practice. Usa nomi di campo per prodotti che appartengono al dominio.
  // Esercizi
  // 1. Crea un prodotto di due Boolean.
  // 2. Destruttura Segment con due pattern annidati.
