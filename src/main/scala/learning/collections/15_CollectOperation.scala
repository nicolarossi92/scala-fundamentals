package learning.collections

/** Definizione. collect filtra e trasforma secondo una funzione parziale.
  * Finalità. Selezionare e trasformare in un unico passo esplicito. Sintassi.
  * Scrivi collect con case e risultato per i valori nel dominio.
  */
object CollectOperation:
  // Esempio fondamentale. Scrivi collect con case e risultato per i valori nel dominio.
  val words = List[Any](1, "a", true).collect { case s: String => s }

  // Esempi aggiuntivi.
  val parsed = List(Some(2), None, Some(0)).collect {
    case Some(n) if n > 0 => n * 2
  }

  // Semantica. Gli input fuori dominio vengono ignorati.
  // Confronto con Java. Java usa spesso filter seguito da map o mapMulti.
  // Errori comuni. Un case jolly introduce tutti i valori nel dominio.
  // Best practice. Usa un pattern di tipo solo quando il tipo è verificabile a runtime.
  // Esercizi
  // 1. Estrai gli interi.
  // 2. Conserva e trasforma i numeri non nulli.
