package learning.patternmatching

/** Definizione. Un pattern variabile cattura il valore corrente. Finalità.
  * Usare il valore selezionato nel corpo del ramo. Sintassi. Usa un nome
  * minuscolo semplice oppure backtick per riferirti a un valore stabile.
  */
object VariablePatterns:
  // Esempio fondamentale. Usa un nome minuscolo semplice oppure backtick per riferirti a un valore stabile.
  def length(text: String): Int = text match
    case value => value.length

  // Esempi aggiuntivi.
  val special = "admin"
  def role(text: String): String = text match
    case `special` => "privilegiato"
    case other     => other.toLowerCase

  // Semantica. Una variabile semplice può rendere superflui tutti i casi seguenti.
  // Confronto con Java. I pattern Java legano variabili insieme a un controllo di tipo o struttura.
  // Errori comuni. case special senza backtick fa binding anziché confronto.
  // Best practice. Scegli un nome che ne descriva il ruolo e usa backtick per i confronti con costanti minuscole.
  // Esercizi
  // 1. Introduci una costante stabile.
  // 2. Cattura un valore e trasformalo.
