package learning.functionalprogramming

/** Definizione. Un modello rende impossibili stati illegali eliminando le loro
  * forme dal tipo. Finalità. Spostare la validazione strutturale dagli if
  * sparsi al costruttore del tipo. Sintassi. Usa casi distinti per collegare la
  * presenza di un dato al caso che lo richiede.
  */
object MakingIllegalStatesUnrepresentable:
  // Esempio fondamentale. Usa casi distinti per collegare la presenza di un dato al caso che lo richiede.
  enum Delivery:
    case Pending
    case Shipped(tracking: String)

  // Esempi aggiuntivi.
  def tracking(delivery: Delivery): Option[String] = delivery match
    case Delivery.Pending       => None
    case Delivery.Shipped(code) => Some(code)

  // Semantica. Il compilatore impedisce di costruire Shipped senza argomento o associare un codice a Pending.
  // Confronto con Java. Java può ottenere un modello simile con tipi sealed e record.
  // Errori comuni. Questo modello non convalida da solo che tracking sia una stringa non vuota.
  // Best practice. Combina un enum con tipi validati se anche i singoli campi hanno invarianti.
  // Esercizi
  // 1. Aggiungi Delivered con tracking e data.
  // 2. Rendi valido anche il contenuto del codice.
