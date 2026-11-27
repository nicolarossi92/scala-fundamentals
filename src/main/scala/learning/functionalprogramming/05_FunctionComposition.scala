package learning.functionalprogramming

/** Definizione. Comporre funzioni pure permette di combinare trasformazioni
  * senza condividere stato. Finalità. Costruire operazioni più grandi da
  * trasformazioni indipendenti. Sintassi. Usa andThen o compose quando il
  * risultato intermedio corrisponde al parametro successivo.
  */
object FunctionComposition:
  // Esempio fondamentale. Usa andThen o compose quando il risultato intermedio corrisponde al parametro successivo.
  val trim: String => String = _.trim
  val nonEmpty: String => Boolean = _.nonEmpty
  val valid = trim.andThen(nonEmpty)

  // Esempi aggiuntivi.
  val length: String => Int = _.length
  val measure = length.compose(trim)
  val result = measure(" A ")

  // Semantica. La funzione risultante esegue i passi in ordine quando è invocata.
  // Confronto con Java. Java Function offre gli stessi combinatori.
  // Errori comuni. Invertire i passaggi può cambiare comportamento o rendere i tipi incompatibili.
  // Best practice. Nomina gli stadi se il contratto del tipo intermedio non spiega da solo il passaggio.
  // Esercizi
  // 1. Componi normalizzazione e confronto.
  // 2. Aggiungi una trasformazione finale del risultato.
