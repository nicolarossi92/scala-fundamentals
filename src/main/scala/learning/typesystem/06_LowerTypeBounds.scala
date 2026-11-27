package learning.typesystem

/** Definizione. Un limite inferiore richiede che il nuovo tipo sia un supertipo
  * di un altro. Finalità. Ampliare il tipo di un contenitore quando vi entra un
  * valore diverso. Sintassi. Scrivi B >: A quando un'operazione deve ampliare
  * un tipo.
  */
object LowerTypeBounds:
  // Esempio fondamentale. Scrivi B >: A quando un'operazione deve ampliare un tipo.
  def prepend[A, B >: A](xs: List[A], value: B): List[B] = value :: xs

  // Esempi aggiuntivi.
  sealed trait Animal
  case object Cat extends Animal
  case object Dog extends Animal
  val pets = prepend[Cat.type, Animal](List(Cat), Dog)

  // Semantica. Il compilatore preserva la compatibilità dei vecchi elementi dopo l'ampliamento.
  // Confronto con Java. In Java ? super T rappresenta un uso correlato, senza dichiarare un parametro come B >: A.
  // Errori comuni. Una List[Cat.type] non può contenere Dog restando dello stesso tipo.
  // Best practice. Mantieni il widening visibile nella firma di ritorno.
  // Esercizi
  // 1. Aggiungi un terzo animale.
  // 2. Prova un'annotazione eccessivamente restrittiva sul risultato.
