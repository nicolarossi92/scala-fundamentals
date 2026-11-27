package learning.typesystem

/** Definizione. Un singleton type identifica il valore di un percorso stabile o
  * un letterale. Finalità. Legare una firma a un particolare valore stabile.
  * Sintassi. Usa nome.type quando nome è stabile.
  */
object SingletonTypes:
  // Esempio fondamentale. Usa nome.type quando nome è stabile.
  object Primary
  val selected: Primary.type = Primary

  // Esempi aggiuntivi.
  val endpoint = new Object
  def exact(value: endpoint.type): endpoint.type = value
  val same = exact(endpoint)

  // Semantica. Il compilatore richiede un valore dimostrabile dello stesso singleton, preservando l'identità statica.
  // Confronto con Java. Java non ha una sintassi generale per il tipo di un singolo oggetto.
  // Errori comuni. Una var non fornisce un percorso stabile per varName.type.
  // Best practice. Usa singleton type quando l'identità del valore fa parte del contratto.
  // Esercizi
  // 1. Aggiungi un altro endpoint.
  // 2. Prova a passare un Object appena creato.
