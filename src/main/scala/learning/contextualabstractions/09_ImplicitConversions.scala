package learning.contextualabstractions

/** Definizione. Una Conversion contestuale adatta un valore quando il tipo
  * richiesto è diverso. Finalità. Adattare tipi automaticamente ai confini di
  * uno scope controllato. Sintassi. Importa scala.language.implicitConversions
  * e definisci given Conversion[Da, A].
  */
object ImplicitConversions:
  // Esempio fondamentale. Importa scala.language.implicitConversions e definisci given Conversion[Da, A].
  import scala.language.implicitConversions
  case class Label(value: String)
  given Conversion[String, Label] with
    def apply(raw: String): Label = Label(raw)

  // Esempi aggiuntivi.
  def render(label: Label): String = label.value.toUpperCase
  val output = render("testo")

  // Semantica. Il compilatore può inserire una conversione compatibile dove manca conformità diretta.
  // Confronto con Java. Java prevede conversioni integrate, come boxing, senza given personalizzate.
  // Errori comuni. Conversioni ampie possono creare ambiguità o nascondere costi e perdita di informazione.
  // Best practice. Preferisci un metodo o una factory esplicita se la conversione ha costi, può fallire o perde informazioni.
  // Esercizi
  // 1. Riscrivi render con costruzione esplicita.
  // 2. Definisci una conversione in uno scope locale.
