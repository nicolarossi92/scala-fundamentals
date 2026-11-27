package learning.functionalprogramming

/** Definizione. Un costruttore validante espone solo valori che soddisfano un
  * vincolo. Finalità. Impedire la creazione di oggetti che violano un vincolo
  * sui loro dati. Sintassi. Nascondi new e restituisci Option o Either da una
  * factory pubblica.
  */
object SmartConstructors:
  // Esempio fondamentale. Nascondi new e restituisci Option o Either da una factory pubblica.
  final class Port private (val value: Int)
  object Port:
    def from(value: Int): Option[Port] =
      Option.when(value >= 1 && value <= 65535)(new Port(value))

  // Esempi aggiuntivi.
  val good = Port.from(443)
  val invalid = Port.from(0)

  // Semantica. Il chiamante deve gestire l'esito prima di ottenere un Port valido.
  // Confronto con Java. Java offre factory statiche e costruttori privati.
  // Errori comuni. Un costruttore pubblico o una copia pubblica non validante possono aggirare il controllo.
  // Best practice. Usa Either se il chiamante deve conoscere il motivo del rifiuto.
  // Esercizi
  // 1. Restituisci un errore descrittivo specifico.
  // 2. Prova i due limiti dell'intervallo.
