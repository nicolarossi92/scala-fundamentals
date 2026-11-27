package learning.typesystem

/** Definizione. Un'ascrizione verifica un tipo atteso per un'espressione.
  * Finalità. Dichiarare la vista statica di un'espressione o fornire un tipo
  * atteso all'inferenza. Sintassi. Scrivi (espressione: Tipo) per influenzare
  * il tipo esposto.
  */
object TypeAscription:
  // Esempio fondamentale. Scrivi (espressione: Tipo) per influenzare il tipo esposto.
  val general = (Some(7): Option[Int])

  // Esempi aggiuntivi.
  val numbers = (List.empty: List[Int])
  val expanded = 1 :: numbers

  // Semantica. Il compilatore verifica la conformità senza introdurre un cast dinamico.
  // Confronto con Java. Un cast Java può eseguire un controllo dinamico; un'annotazione locale è un confronto più vicino.
  // Errori comuni. (3: String) non rende 3 una stringa.
  // Best practice. Usa l'ascrizione per rendere intenzionale un ampliamento, senza introdurre cast.
  // Esercizi
  // 1. Ascrivi il tipo di una lambda.
  // 2. Mostra il tipo inferito prima e dopo un'ascrizione.
