package learning.collections

/** Definizione. zip accoppia posizioni corrispondenti e unzip separa le
  * componenti. Finalità. Associare sequenze per posizione e ricavare le loro
  * proiezioni. Sintassi. Usa left.zip(right) e chiama unzip su coppie.
  */
object ZipAndUnzip:
  // Esempio fondamentale. Usa left.zip(right) e chiama unzip su coppie.
  val entries = List("a", "b").zip(List(2, 3))

  // Esempi aggiuntivi.
  val (names, values) = entries.unzip
  val indexed = List("x", "y").zipWithIndex

  // Semantica. zip tronca all'input più corto.
  // Confronto con Java. Java può accoppiare per indici o usare una libreria.
  // Errori comuni. zip non segnala lunghezze diverse.
  // Best practice. Controlla le lunghezze prima di zip quando troncare sarebbe un errore.
  // Esercizi
  // 1. Accoppia liste disuguali.
  // 2. Inverti le componenti prima di unzip.
