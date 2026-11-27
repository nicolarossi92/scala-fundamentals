package learning.typesystem

/** Definizione. Un limite superiore richiede che un tipo sia sottotipo di un
  * altro. Finalità. Usare una capacità comune senza perdere il sottotipo
  * preciso. Sintassi. Scrivi A <: Limite per usare i membri garantiti dal
  * limite.
  */
object UpperTypeBounds:
  // Esempio fondamentale. Scrivi A <: Limite per usare i membri garantiti dal limite.
  trait Named:
    def name: String
  def label[A <: Named](value: A): String = value.name

  // Esempi aggiuntivi.
  case class User(name: String) extends Named
  def preserve[A <: Named](value: A): (String, A) = (label(value), value)

  // Semantica. Il compilatore esclude valori estranei a Named e conserva A in uscita.
  // Confronto con Java. Java usa T extends Named.
  // Errori comuni. label("Ada") fallisce perché String non estende Named.
  // Best practice. Richiedi il limite più generale che garantisce i membri usati.
  // Esercizi
  // 1. Aggiungi un'altra implementazione.
  // 2. Restituisci l'intero input da un metodo limitato.
