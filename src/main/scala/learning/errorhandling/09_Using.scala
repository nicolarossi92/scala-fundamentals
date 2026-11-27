package learning.errorhandling

/** Definizione. Using gestisce una risorsa e ne assicura il rilascio dopo il
  * corpo. Finalità. Prova Using.Manager su due reader. Sintassi. Usa
  * Using(acquisizione)(uso) con una risorsa AutoCloseable.
  */
object UsingExamples:
  // Esempio fondamentale. Usa Using(acquisizione)(uso) con una risorsa AutoCloseable.
  import scala.util.Using
  val read = Using(new java.io.StringReader("A"))(_.read())

  // Esempi aggiuntivi.
  def firstLine(text: String): scala.util.Try[String] =
    Using(new java.io.BufferedReader(new java.io.StringReader(text)))(
      _.readLine()
    )

  // Semantica. Using restituisce Try e gestisce anche fallimenti nella chiusura; per più risorse, Using.Manager le rilascia in ordine inverso.
  // Confronto con Java. Java offre try-with-resources.
  // Errori comuni. Restituire il reader dal corpo consegna una risorsa già chiusa.
  // Best practice. Prova Using.Manager su due reader.
  // Esercizi
  // 1. Non far uscire risorse aperte dallo scope di Using.
  // 2. Leggi due caratteri.
