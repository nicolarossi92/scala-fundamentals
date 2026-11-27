package learning.objectorientation

/** Definizione. Un trait descrive un comportamento componibile. Finalità.
  * Condividere comportamenti tra implementazioni diverse. Sintassi. Dichiara
  * trait e componi con extends e with.
  */
object Traits:
  // Esempio fondamentale. Dichiara trait e componi con extends e with.
  trait Named:
    def name: String

  // Esempi aggiuntivi.
  trait Greeting extends Named:
    def greet: String = s"Ciao $name"
  class User(val name: String) extends Greeting

  // Semantica. Una classe concreta deve soddisfare i membri astratti.
  // Confronto con Java. Un'interfaccia Java può avere metodi default, Scala ammette anche stato nei trait.
  // Errori comuni. Una classe priva di name resta astratta.
  // Best practice. Mantieni ridotti i requisiti astratti dei trait riusabili.
  // Esercizi
  // 1. Aggiungi un altro trait.
  // 2. Fornisci name con un def.
