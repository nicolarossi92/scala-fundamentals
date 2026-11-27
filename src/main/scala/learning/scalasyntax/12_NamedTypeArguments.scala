package learning.scalasyntax

/** Definizione. Gli argomenti di tipo nominati associano un tipo concreto al
  * nome di un parametro di metodo. Finalità. Mostrare come si selezionerebbero
  * parametri non consecutivi e quali alternative offre la build stabile.
  * Sintassi. La forma sperimentale usa metodo[B = Tipo]; con Scala 3.3.9 in
  * questo progetto usa l'ordine posizionale o l'inferenza.
  */
object NamedTypeArguments:
  // Esempio fondamentale. La forma sperimentale usa metodo[B = Tipo]; con Scala 3.3.9 in questo progetto usa l'ordine posizionale o l'inferenza.
  def pair[A, B](a: A, b: B): (A, B) = (a, b)
  val explicit = pair[String, Int]("A", 2)

  // Esempi aggiuntivi.
  val inferred: (String, Int) = pair("A", 2)
  // pair[B = Int]("A", 2) richiede namedTypeArguments, non abilitato nella build.

  // Semantica. La forma sperimentale può riordinare i parametri nominati e inferire quelli omessi. Il controllo rimane statico.
  // Confronto con Java. Java usa argomenti di tipo posizionali o inferenza.
  // Errori comuni. Mescolare argomenti nominati e posizionali non è ammesso dalla sintassi sperimentale.
  // Best practice. Mantieni inferenza o argomenti posizionali nel codice che deve compilare senza feature sperimentali.
  // Esercizi
  // 1. Dichiara un metodo a tre parametri di tipo.
  // 2. Ottieni il tipo desiderato usando inferenza e ascrizione.
