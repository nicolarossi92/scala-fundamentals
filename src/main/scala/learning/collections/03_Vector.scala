package learning.collections

/** Definizione. Vector è una sequenza immutabile adatta anche agli accessi per
  * indice. Finalità. Mantenere versioni immutabili con accesso efficiente per
  * indice. Sintassi. Costruisci con Vector(...) e usa updated(indice, valore).
  */
object VectorExamples:
  // Esempio fondamentale. Costruisci con Vector(...) e usa updated(indice, valore).
  val data = Vector(2, 4, 6)
  val middle = data(1)

  // Esempi aggiuntivi.
  val modified = data.updated(1, 5)
  val extended = modified :+ 8

  // Semantica. La rappresentazione ad albero condivide parti intatte con la versione precedente.
  // Confronto con Java. ArrayList Java supporta accesso per indice ma è modificabile.
  // Errori comuni. updated non modifica data e fallisce su un indice fuori intervallo.
  // Best practice. Scegli Vector quando devi leggere o aggiornare frequentemente posizioni arbitrarie.
  // Esercizi
  // 1. Confronta data e modified.
  // 2. Aggiorna l'ultimo elemento.
