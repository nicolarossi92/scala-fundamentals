package learning.functions

/** Definizione. Il segnaposto _ abbrevia i parametri di una lambda. Finalità.
  * Abbreviare lambda elementari che usano ogni parametro una volta. Sintassi.
  * Ogni segnaposto rappresenta un parametro distinto.
  */
object PlaceholderSyntax {
  // Esempio fondamentale. Ogni segnaposto rappresenta un parametro distinto.
  val doubled = List(1, 2).map(_ * 2)

  // Esempi aggiuntivi. Abbreviare lambda elementari che usano ogni parametro una volta.
  val add: (Int, Int) => Int = _ + _
  val total = List(2, 3).foldLeft(0)(_ + _)

  // Semantica. Il compilatore espande i segnaposto usando il tipo atteso.
  // Confronto con Java. Java richiede parametri nominati o method reference.
  // Errori comuni. map(_ + _) introduce due parametri dove ne serve uno.
  // Best practice. Nomina il parametro quando deve comparire più volte.
  // Esercizi
  // 1. Riscrivi map con una lambda esplicita.
  // 2. Usa due segnaposto per confrontare interi.
}
