package learning.errorhandling

/** Definizione. try valuta un blocco e catch può gestire un'eccezione con
  * pattern. Finalità. Recuperare un errore specifico o rilasciare risorse anche
  * in caso di fallimento. Sintassi. Scrivi try espressione catch con casi e
  * aggiungi finally quando serve.
  */
object TryCatchFinally:
  // Esempio fondamentale. Scrivi try espressione catch con casi e aggiungi finally quando serve.
  def parse(raw: String): Int =
    try raw.toInt
    catch case _: NumberFormatException => 0

  // Esempi aggiuntivi.
  def observe(raw: String, done: () => Unit): Int =
    try parse(raw)
    finally done()

  // Semantica. finally esegue la finalizzazione quando il controllo lascia il try e il suo valore è scartato; un suo throw può mascherare l'errore precedente.
  // Confronto con Java. Java offre try/catch/finally con una struttura simile.
  // Errori comuni. Gestire tutte le eccezioni come input invalido nasconde guasti estranei alla conversione.
  // Best practice. Cattura solo le eccezioni gestibili qui e usa Using per le risorse supportate.
  // Esercizi
  // 1. Gestisci un formato non valido con Option.
  // 2. Osserva il callback dopo un lancio.
