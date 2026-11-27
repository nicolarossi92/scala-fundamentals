package learning.metaprogramming

/** Definizione. La derivazione può espandere un algoritmo statico sui tipi dei
  * campi per costruire un'istanza. Finalità. Costruire istanze in base alla
  * struttura di un modello con controlli statici. Sintassi. Leggi
  * MirroredElemLabels e usa inline match su erasedValue per una tupla di tipi.
  */
object CompileTimeTypeClassDerivation:
  // Esempio fondamentale. Leggi MirroredElemLabels e usa inline match su erasedValue per una tupla di tipi.
  import scala.compiletime.{constValue, erasedValue}
  import scala.deriving.Mirror
  trait FieldNames[A]:
    def names: List[String]
  object FieldNames:
    def instance[A](labels: List[String]): FieldNames[A] = new FieldNames[A]:
      def names: List[String] = labels
    inline def derived[A](using mirror: Mirror.ProductOf[A]): FieldNames[A] =
      instance[A](labelsOf[mirror.MirroredElemLabels])
    inline def labelsOf[Labels <: Tuple]: List[String] =
      inline erasedValue[Labels] match
        case _: EmptyTuple     => Nil
        case _: (head *: tail) => constValue[head].toString :: labelsOf[tail]

  // Esempi aggiuntivi.
  case class User(name: String, age: Int) derives FieldNames
  case class Empty() derives FieldNames
  val names = summon[FieldNames[User]].names
  val noNames = summon[FieldNames[Empty]].names

  // Semantica. Il controllo e l'espansione della ricorsione sui tipi sono statici. La costruzione della lista e dell'istanza avviene nel codice runtime risultante.
  // Confronto con Java. Java potrebbe usare un annotation processor per generare accessori ai campi.
  // Errori comuni. Un Mirror.SumOf non soddisfa il requisito ProductOf di derived.
  // Best practice. Mantieni piccola la ricorsione inline e delega a metodi ordinari la costruzione runtime.
  // Esercizi
  // 1. Aggiungi un campo a User.
  // 2. Adatta la derivazione per leggere i nomi dei casi di una somma.
