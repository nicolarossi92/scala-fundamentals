package learning.collections

/** Definizione. Iterator espone un cursore consumabile sugli elementi.
  * Finalità. Attraversare sorgenti monouso senza elaborarle prima interamente.
  * Sintassi. Usa hasNext, next o combinatori come map e take.
  */
object IteratorExamples:
  // Esempio fondamentale. Usa hasNext, next o combinatori come map e take.
  def first(): Int = Iterator(1, 2).next()

  // Esempi aggiuntivi.
  def prefix(values: Iterator[Int]): List[Int] =
    values.map(_ * 2).take(3).toList

  // Semantica. Le trasformazioni sono generalmente demandate al consumo e il cursore avanza.
  // Confronto con Java. Java Iterator espone hasNext e next, Stream offre una pipeline analoga.
  // Errori comuni. Riutilizzare un iteratore già consumato non ripete gli elementi.
  // Best practice. Conserva la sorgente originale o crea un nuovo iteratore per attraversamenti ripetuti.
  // Esercizi
  // 1. Consuma solo due elementi.
  // 2. Confronta iteratori distinti costruiti dalla stessa lista.
