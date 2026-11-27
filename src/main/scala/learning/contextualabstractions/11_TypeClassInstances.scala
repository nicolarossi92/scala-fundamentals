package learning.contextualabstractions

/** Definizione. Un'istanza di type class definisce il comportamento per un tipo
  * concreto. Finalità. Personalizzare una stessa operazione per tipi diversi.
  * Sintassi. Usa una given per ogni combinazione ragionevole fra operazione e
  * tipo.
  */
object TypeClassInstances:
  // Esempio fondamentale. Usa una given per ogni combinazione ragionevole fra operazione e tipo.
  trait Render[A]:
    def text(value: A): String
  given integer: Render[Int] with
    def text(value: Int): String = value.toString

  // Esempi aggiuntivi.
  given boolean: Render[Boolean] with
    def text(value: Boolean): String = if value then "sì" else "no"
  def render[A](value: A)(using instance: Render[A]): String =
    instance.text(value)
  val shown = (render(7), render(true))

  // Semantica. Le istanze sono testabili come valori e il compilatore seleziona quella richiesta dal tipo statico.
  // Confronto con Java. Java può scegliere esplicitamente uno Strategy per ogni tipo.
  // Errori comuni. Due istanze concorrenti dello stesso tipo possono rendere ambigua la ricerca.
  // Best practice. Mantieni le istanze coerenti con le leggi o le aspettative dichiarate dalla type class.
  // Esercizi
  // 1. Aggiungi un Render[String].
  // 2. Passa un'istanza alternativa con using esplicito.
