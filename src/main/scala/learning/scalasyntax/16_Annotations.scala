package learning.scalasyntax

/** Definizione. Un'annotazione associa metadati o controlli a una definizione.
  * Finalità. Associare controlli statici o metadati alle definizioni. Sintassi.
  * Premetti @Nome e specifica eventuali argomenti prima della definizione.
  */
object Annotations:
  // Esempio fondamentale. Premetti @Nome e specifica eventuali argomenti prima della definizione.
  @scala.annotation.tailrec
  def down(n: Int): Int = if n <= 0 then 0 else down(n - 1)

  // Esempi aggiuntivi.
  class Label(val value: String) extends scala.annotation.StaticAnnotation
  @Label("esempio")
  def twice(n: Int): Int = n * 2

  // Semantica. L'effetto dipende dall'annotazione: tailrec verifica il metodo, mentre Label non introduce automaticamente comportamento runtime.
  // Confronto con Java. Java espone annotazioni con retention specificata e strumenti di elaborazione.
  // Errori comuni. Una StaticAnnotation Scala non diventa automaticamente osservabile dalla riflessione Java.
  // Best practice. Verifica chi consuma l'annotazione e quale retention offre prima di dipendere dai metadati.
  // Esercizi
  // 1. Annota una seconda definizione con Label.
  // 2. Trasforma down in una forma non in coda e osserva il controllo.
