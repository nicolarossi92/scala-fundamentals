package learning.fundamentals

/** Definizione. Nothing è il tipo inferiore della gerarchia Scala e non
  * possiede valori. Finalità. Tipizzare espressioni che non restituiscono
  * normalmente e rappresentare contenitori vuoti covarianti. Sintassi. Dichiara
  * : Nothing su un metodo che termina sempre con throw.
  */
object Nothing {
  // Esempio fondamentale. Dichiara : Nothing su un metodo che termina sempre con throw.
  def fail(message: String): Nothing = throw new IllegalArgumentException(
    message
  )

  // Esempi aggiuntivi. Tipizzare espressioni che non restituiscono normalmente e rappresentare contenitori vuoti covarianti.
  def requireName(input: Option[String]): String =
    input.getOrElse(
      fail("nome mancante")
    ) // Il ramo che lancia è compatibile con String.
  val empty: List[Nothing] = Nil

  // Semantica. Nothing è sottotipo di ogni tipo, quindi List[Nothing] è sottotipo di List[String] per covarianza.
  // Confronto con Java. Java non espone un tipo inferiore generale utilizzabile nelle firme.
  // Errori comuni. def impossible: Nothing = () fallisce perché Unit non è Nothing.
  // Best practice. Riserva Nothing a percorsi che non restituiscono o a tipi astratti opportuni.
  // Esercizi
  // 1. Assegna Nil a List[Int].
  // 2. Modella un ramo di errore con throw in un if.
}
