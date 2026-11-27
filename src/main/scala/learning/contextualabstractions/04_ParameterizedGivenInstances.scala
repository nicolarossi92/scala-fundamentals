package learning.contextualabstractions

/** Definizione. Una given parametrica costruisce istanze per una famiglia di
  * tipi. Finalità. Costruire un'istanza composta riusando quella del parametro
  * interno. Sintassi. Dichiara given nome[A](using dipendenza: Tipo[A]):
  * Risultato[A] with.
  */
object ParameterizedGivenInstances:
  // Esempio fondamentale. Dichiara given nome[A](using dipendenza: Tipo[A]): Risultato[A] with.
  trait Show[A]:
    def text(value: A): String
  given Show[Int] with
    def text(value: Int): String = value.toString

  // Esempi aggiuntivi.
  given optional[A](using item: Show[A]): Show[Option[A]] with
    def text(value: Option[A]): String = value.fold("assente")(item.text)
  val shown = summon[Show[Option[Int]]].text(Some(7))

  // Semantica. La ricerca di Show[Option[Int]] avvia quella per Show[Int] e applica la given parametrica.
  // Confronto con Java. Java richiede tipicamente una factory generica invocata a mano.
  // Errori comuni. Senza l'istanza dell'elemento la derivazione non è applicabile.
  // Best practice. Fai dipendere la given da requisiti più semplici per rendere comprensibile la catena di ricerca.
  // Esercizi
  // 1. Aggiungi una given per String.
  // 2. Richiedi Show[Option[Option[Int]]].
