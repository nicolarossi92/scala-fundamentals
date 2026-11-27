package learning.errorhandling

/** Definizione. Un'eccezione interrompe il percorso normale e risale la pila.
  * Finalità. Segnalare guasti che interrompono il calcolo normale. Sintassi.
  * Usa throw con un valore Throwable.
  */
object Exceptions:
  // Esempio fondamentale. Usa throw con un valore Throwable.
  def fail(): Nothing = throw new IllegalStateException("stato inatteso")

  // Esempi aggiuntivi.
  def ratio(n: Int, d: Int): Int =
    require(d != 0, "divisore nullo")
    n / d

  // Semantica. throw ha tipo Nothing e non dichiara l'errore nella firma del metodo Scala.
  // Confronto con Java. Java impone la dichiarazione o la cattura di molte eccezioni controllate.
  // Errori comuni. Catturare Throwable indiscriminatamente può assorbire errori fatali.
  // Best practice. Per fallimenti di dominio attesi privilegia un valore tipizzato che il chiamante possa interpretare.
  // Esercizi
  // 1. Distingui input invalidi da guasti inattesi.
  // 2. Rendi esplicito il contratto di ratio con Either.
