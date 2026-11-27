package learning.typesystem

/** Definizione. Un alias assegna un altro nome allo stesso tipo. Finalità.
  * Accorciare firme lunghe o esplicitare il ruolo di un tipo esistente.
  * Sintassi. Scrivi type Nome = Tipo, con eventuali parametri.
  */
object TypeAliases:
  // Esempio fondamentale. Scrivi type Nome = Tipo, con eventuali parametri.
  type UserId = Long
  val user: UserId = 4L

  // Esempi aggiuntivi.
  type Lookup[A] = Map[UserId, A]
  val names: Lookup[String] = Map(user -> "Ada")

  // Semantica. Alias e tipo espanso sono intercambiabili: il compilatore verifica il tipo espanso, senza distinguere un Long da UserId.
  // Confronto con Java. Java non ha alias di tipo aperti equivalenti.
  // Errori comuni. Un alias non impedisce di passare l'identificativo di un altro dominio basato su Long.
  // Best practice. Usa un tipo opaco se due identificativi con la stessa rappresentazione devono restare distinti.
  // Esercizi
  // 1. Crea un alias per una coppia.
  // 2. Aggiungi un alias parametrico per Either.
