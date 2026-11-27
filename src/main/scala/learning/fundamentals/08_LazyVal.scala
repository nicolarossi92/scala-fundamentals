package learning.fundamentals

/** Definizione. Un lazy val differisce il calcolo fino al primo accesso
  * riuscito. Finalità. Evitare lavoro quando un valore potrebbe non essere
  * richiesto. Sintassi. Premetti lazy alla dichiarazione val.
  */
object LazyVal {
  // Esempio fondamentale. Premetti lazy alla dichiarazione val.
  lazy val summary: String = List(2, 3).sum.toString

  // Esempi aggiuntivi. Evitare lavoro quando un valore potrebbe non essere richiesto.
  def demo(): (Int, Int) =
    var evaluations = 0
    lazy val value = { evaluations += 1; 40 }
    val total = value + value // Il calcolo riesce una sola volta.
    (total, evaluations)

  // Semantica. Dopo un'inizializzazione riuscita gli accessi riutilizzano il risultato, mentre un fallimento consente un nuovo tentativo.
  // Confronto con Java. Java richiede un meccanismo esplicito per ritardare e memorizzare un valore.
  // Errori comuni. Un ciclo di inizializzazione tra lazy val può bloccarsi.
  // Best practice. Usalo per calcoli differibili ed evita dipendenze cicliche.
  // Esercizi
  // 1. Aggiungi un terzo accesso e prevedi il contatore.
  // 2. Sostituisci lazy val con def e confronta le valutazioni.
}
