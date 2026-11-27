package learning.collections

/** Definizione. Le collezioni immutabili preservano i valori precedenti, le
  * mutabili aggiornano un'istanza. Finalità. Distinguere aggiornamenti locali
  * da valori sicuri da condividere. Sintassi. Usa List per dati immutabili e
  * scala.collection.mutable per buffer modificabili.
  */
object ImmutableAndMutableCollections:
  // Esempio fondamentale. Usa List per dati immutabili e scala.collection.mutable per buffer modificabili.
  val original = List(1, 2)
  val updated = 0 :: original

  // Esempi aggiuntivi.
  val buffer = scala.collection.mutable.ArrayBuffer(1, 2)
  buffer += 3
  val snapshot = buffer.toVector

  // Semantica. Gli alias osservano gli aggiornamenti della stessa raccolta mutabile.
  // Confronto con Java. Java separa collezioni modificabili, viste non modificabili e copie immutabili.
  // Errori comuni. Un val che punta a un buffer consente comunque di modificarne il contenuto.
  // Best practice. Limita le raccolte mutabili a uno scope controllato e restituisci snapshot immutabili.
  // Esercizi
  // 1. Mostra l'effetto di un alias.
  // 2. Verifica che lo snapshot resti invariato.
