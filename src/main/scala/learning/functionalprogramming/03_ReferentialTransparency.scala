package learning.functionalprogramming

/** Definizione. La trasparenza referenziale permette di sostituire
  * un'espressione con il suo valore a parità di comportamento osservabile.
  * Finalità. Semplificare il ragionamento e il riuso del risultato di un
  * calcolo. Sintassi. Confronta la riesecuzione di un calcolo puro con il riuso
  * del suo risultato.
  */
object ReferentialTransparency:
  // Esempio fondamentale. Confronta la riesecuzione di un calcolo puro con il riuso del suo risultato.
  def double(n: Int): Int = n * 2
  val total = double(3) + double(3)

  // Esempi aggiuntivi.
  val cached = double(3)
  val same = cached + cached

  // Semantica. Il riuso è lecito perché double non modifica lo stato né osserva dati variabili.
  // Confronto con Java. Il principio vale anche per espressioni Java pure.
  // Errori comuni. Sostituire due chiamate che incrementano un contatore con un risultato memorizzato cambia il comportamento.
  // Best practice. Applica la sostituzione solo dopo aver individuato eventuali dipendenze o effetti.
  // Esercizi
  // 1. Prova la sostituzione con una funzione String => Int.
  // 2. Costruisci un controesempio con una var locale.
