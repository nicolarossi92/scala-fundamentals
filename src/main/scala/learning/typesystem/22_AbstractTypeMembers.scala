package learning.typesystem

/** Definizione. Un membro di tipo astratto lascia alla sottoclasse la scelta
  * del tipo concreto. Finalità. Far scegliere all'implementazione il tipo
  * mantenendolo collegato al ricevitore. Sintassi. Scrivi type Item in un trait
  * e assegnagli un alias nell'implementazione.
  */
object AbstractTypeMembers:
  // Esempio fondamentale. Scrivi type Item in un trait e assegnagli un alias nell'implementazione.
  trait Reader:
    type Item
    def read: Item

  // Esempi aggiuntivi.
  object CountReader extends Reader:
    type Item = Int
    def read: Int = 3
  val result: Int = CountReader.read

  // Semantica. Il compilatore lega read al membro Item del ricevitore e impedisce implementazioni con ritorno incompatibile.
  // Confronto con Java. Java usa parametri generici per modellare spesso la stessa associazione.
  // Errori comuni. Con un riferimento annotato Reader il tipo può restare astratto.
  // Best practice. Esponi un raffinamento o un alias concreto quando il chiamante deve conoscere il tipo scelto.
  // Esercizi
  // 1. Implementa Reader per String.
  // 2. Aggiungi un upper bound a Item.
