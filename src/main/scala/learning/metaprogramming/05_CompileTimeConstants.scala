package learning.metaprogramming

/** Definizione. constValue ricava a compilazione il valore di un tipo costante.
  * Finalità. Portare una costante dal livello dei tipi al codice generato.
  * Sintassi. Importa scala.compiletime.constValue e applicalo a un tipo
  * letterale.
  */
object CompileTimeConstants:
  // Esempio fondamentale. Importa scala.compiletime.constValue e applicalo a un tipo letterale.
  import scala.compiletime.constValue
  val status: Int = constValue[200]

  // Esempi aggiuntivi.
  type Protocol = "http"
  val protocol: String = constValue[Protocol]

  // Semantica. La chiamata viene sostituita dal valore costante; il risultato può poi essere usato a runtime.
  // Confronto con Java. Java ha espressioni costanti ma non ricava valori da tipi letterali generali.
  // Errori comuni. constValue[Int] fallisce perché Int non identifica un valore unico.
  // Best practice. Usa constValueOpt se il tipo può legittimamente non essere singleton.
  // Esercizi
  // 1. Ricava un Boolean da un tipo letterale.
  // 2. Confronta constValue e constValueOpt su un tipo ampio.
