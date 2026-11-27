package learning.contextualabstractions

/** Definizione. Una given anonima omette il nome sorgente dell'istanza.
  * Finalità. Dichiarare un'istanza senza introdurre un nome pubblico stabile.
  * Sintassi. Scrivi given Tipo = espressione o given Tipo with corpo.
  */
object AnonymousGivenInstances:
  // Esempio fondamentale. Scrivi given Tipo = espressione o given Tipo with corpo.
  trait Label[A]:
    def show(value: A): String
  given Label[Int] with
    def show(value: Int): String = value.toString

  // Esempi aggiuntivi.
  def label[A](value: A)(using instance: Label[A]): String =
    instance.show(value)
  val output = label(42)

  // Semantica. Il compilatore sintetizza il nome e risolve l'istanza per tipo.
  // Confronto con Java. Un'implementazione anonima Java va comunque passata o registrata esplicitamente.
  // Errori comuni. Non fare affidamento sul nome sintetizzato come API.
  // Best practice. Dai un nome alla given quando deve essere scelta o importata individualmente.
  // Esercizi
  // 1. Aggiungi una given anonima per Boolean.
  // 2. Usa summon per recuperare l'istanza.
