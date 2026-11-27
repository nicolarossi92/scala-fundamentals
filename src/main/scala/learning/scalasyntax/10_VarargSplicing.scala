package learning.scalasyntax

/** Definizione. Lo splicing espande una sequenza nella posizione di un
  * parametro ripetuto. Finalità. Usare una sequenza già costruita come lista di
  * argomenti ripetuti. Sintassi. Scrivi metodo(sequenza*) con l'asterisco dopo
  * l'espressione.
  */
object VarargSplicing:
  // Esempio fondamentale. Scrivi metodo(sequenza*) con l'asterisco dopo l'espressione.
  def sum(values: Int*): Int = values.sum
  val numbers = List(1, 2, 3)
  val total = sum(numbers*)

  // Esempi aggiuntivi.
  def label(prefix: String, names: String*): String =
    prefix + names.mkString(", ")
  val greeting = label("Ciao ", Vector("Ada", "Lin")*)

  // Semantica. Il compilatore controlla l'omogeneità degli elementi rispetto alla firma ripetuta.
  // Confronto con Java. Java può passare un array al parametro varargs senza l'asterisco al punto di chiamata.
  // Errori comuni. sum(numbers) consegna un solo valore List[Int] dove servono Int.
  // Best practice. Passa una sequenza ordinaria se l'API non trae vantaggio da chiamate con argomenti singoli.
  // Esercizi
  // 1. Espandi una sequenza vuota.
  // 2. Passa un prefisso e una lista calcolata.
