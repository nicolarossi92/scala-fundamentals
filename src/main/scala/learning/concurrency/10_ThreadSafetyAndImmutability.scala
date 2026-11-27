package learning.concurrency

/** Definizione. I valori immutabili possono essere letti senza coordinare
  * modifiche interne. Finalità. Condividere snapshot coerenti e pubblicare
  * aggiornamenti senza modificare quelli precedenti. Sintassi. Conserva dati in
  * case class e usa strumenti atomici se un riferimento condiviso deve
  * cambiare.
  */
object ThreadSafetyAndImmutability:
  // Esempio fondamentale. Conserva dati in case class e usa strumenti atomici se un riferimento condiviso deve cambiare.
  case class State(events: Vector[String])
  def appended(state: State, event: String): State =
    state.copy(events = state.events :+ event)

  // Esempi aggiuntivi.
  class History:
    private val latest =
      new java.util.concurrent.atomic.AtomicReference(State(Vector.empty))
    def add(event: String): State =
      latest.updateAndGet(state => appended(state, event))
    def snapshot: State = latest.get()

  // Semantica. La pubblicazione del riferimento è atomica. updateAndGet può rieseguire la funzione, che qui è pura.
  // Confronto con Java. Java offre le stesse classi atomiche e strutture immutabili o copie difensive.
  // Errori comuni. Un campo Array mutabile invaliderebbe la garanzia dello snapshot; effetti in updateAndGet potrebbero ripetersi.
  // Best practice. Mantieni pura la trasformazione eseguita da updateAndGet, che può essere ripetuta.
  // Esercizi
  // 1. Aggiungi un contatore immutabile allo stato.
  // 2. Verifica che uno snapshot precedente resti invariato.
