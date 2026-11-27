package learning.functionalprogramming

/** Definizione. Un effetto collaterale cambia o osserva il mondo oltre al
  * risultato dichiarato. Finalità. Isolare l'interazione con l'esterno dalla
  * logica trasformativa. Sintassi. Separa il calcolo dei dati dall'operazione
  * che li stampa o li modifica.
  */
object SideEffects:
  // Esempio fondamentale. Separa il calcolo dei dati dall'operazione che li stampa o li modifica.
  def format(value: Int): String = s"totale $value"

  // Esempi aggiuntivi.
  def report(values: List[Int], write: String => Unit): Unit =
    write(format(values.sum))

  // Semantica. report invoca un effetto fornito dal chiamante; format può essere verificata separatamente.
  // Confronto con Java. Java può iniettare un Consumer per separare uscita e calcolo.
  // Errori comuni. Memorizzare write(…) in un val lo esegue subito.
  // Best practice. Concentra gli effetti nei punti di ingresso e rendi pure le trasformazioni interne.
  // Esercizi
  // 1. Passa println come destinazione.
  // 2. Usa un buffer locale per rilevare cosa viene scritto.
