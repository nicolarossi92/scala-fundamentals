package learning.typesystem

/** Definizione. La contravarianza inverte la relazione di sottotipo nei tipi
  * parametrizzati. Finalità. Riutilizzare un consumatore generale in un
  * contesto che richiede un caso specifico. Sintassi. Dichiara -A per un tipo
  * che consuma A.
  */
object Contravariance:
  // Esempio fondamentale. Dichiara -A per un tipo che consuma A.
  trait Sink[-A]:
    def write(value: A): String

  // Esempi aggiuntivi.
  val wide: Sink[Any] = value => value.toString
  val narrow: Sink[String] = wide
  val rendered = narrow.write("A")

  // Semantica. Un consumatore universale è sicuro dove si consumano soltanto String; il compilatore impedisce di esporre A come risultato diretto.
  // Confronto con Java. Java usa ? super String sul consumatore.
  // Errori comuni. Un Sink[String] non può essere assegnato a Sink[Any].
  // Best practice. Usa la contravarianza per API che consumano valori e non li restituiscono come A.
  // Esercizi
  // 1. Definisci Sink[Int].
  // 2. Passa wide dove serve Sink[Boolean].
