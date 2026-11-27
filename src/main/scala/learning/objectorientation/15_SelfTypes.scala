package learning.objectorientation

/** Definizione. Un self type richiede che l'istanza mista soddisfi un altro
  * tipo. Finalità. Dichiarare un requisito di composizione senza estendere
  * nominalmente un altro tipo. Sintassi. Scrivi self: Tipo => all'inizio del
  * corpo del trait.
  */
object SelfTypes:
  // Esempio fondamentale. Scrivi self: Tipo => all'inizio del corpo del trait.
  trait Store:
    def load: String
  trait Reader:
    self: Store =>
    def read: String = load

  // Esempi aggiuntivi.
  class Memory extends Store with Reader:
    def load: String = "dati"
  val result = new Memory().read

  // Semantica. Il requisito è controllato alla composizione e Reader non eredita nominalmente da Store.
  // Confronto con Java. Java esprime in genere il requisito con ereditarietà o iniezione.
  // Errori comuni. Una classe con Reader soltanto non soddisfa lo self type.
  // Best practice. Per dipendenze semplici valuta un parametro di costruttore, che rende esplicito il valore richiesto.
  // Esercizi
  // 1. Aggiungi una seconda implementazione Store.
  // 2. Prova a introdurre un secondo requisito.
