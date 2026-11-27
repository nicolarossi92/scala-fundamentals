package learning.contextualabstractions

/** Definizione. derives genera la given pubblica di una type class per un tipo
  * compatibile. Finalità. Evitare istanze ripetitive quando il comportamento
  * dipende dalla forma del modello. Sintassi. Dichiara un metodo derived nel
  * companion della type class e scrivi derives sul modello.
  */
object TypeClassDerivation:
  // Esempio fondamentale. Dichiara un metodo derived nel companion della type class e scrivi derives sul modello.
  trait Columns[A]:
    def name: String
  object Columns:
    def instance[A](label: String): Columns[A] = new Columns[A] {
      def name: String = label
    }
    inline def derived[A](using
        mirror: scala.deriving.Mirror.Of[A]
    ): Columns[A] =
      val label = scala.compiletime.constValue[mirror.MirroredLabel]
      instance[A](label)

  // Esempi aggiuntivi.
  case class Person(name: String) derives Columns
  val modelName = summon[Columns[Person]].name

  // Semantica. Il compilatore sintetizza una given che invoca derived. L'esempio legge il nome statico dal Mirror.
  // Confronto con Java. In Java si ricorre spesso a generazione con annotation processor o riflessione.
  // Errori comuni. derives fallisce se derived richiede una struttura che il tipo non offre.
  // Best practice. Usa un'istanza manuale quando un tipo richiede una regola particolare.
  // Esercizi
  // 1. Deriva Columns per una seconda case class.
  // 2. Leggi anche i nomi dei campi.
