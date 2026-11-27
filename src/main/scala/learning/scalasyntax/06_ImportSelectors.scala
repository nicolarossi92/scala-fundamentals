package learning.scalasyntax

/** Definizione. I selettori importano, rinominano o escludono membri di un
  * contenitore. Finalità. Importare soltanto i nomi richiesti e gestire
  * conflitti nello scope. Sintassi. Usa import percorso.{Nome, Altro} per
  * selezionare più nomi.
  */
object ImportSelectors:
  // Esempio fondamentale. Usa import percorso.{Nome, Altro} per selezionare più nomi.
  import scala.util.{Success, Try}
  val parsed: Try[Int] = Success(3)

  // Esempi aggiuntivi.
  object Source:
    val first = 1
    val ignored = 2
    val third = 3
  def sum: Int =
    import Source.{ignored as _, *}
    first + third

  // Semantica. Gli import operano nello scope lessicale e non copiano o inizializzano automaticamente i membri.
  // Confronto con Java. Java consente un import per nome oppure wildcard, senza selettori raggruppati.
  // Errori comuni. Usare ignored dove è escluso lascia il riferimento senza definizione in questo scope.
  // Best practice. Preferisci selettori espliciti quando i nomi provengono da più sorgenti.
  // Esercizi
  // 1. Sostituisci il wildcard con due selettori.
  // 2. Importa un membro con un alias.
