package learning.fundamentals

/** Definizione. L'inferenza ricava tipi da inizializzatori e contesto.
  * Finalità. Ridurre le annotazioni ripetitive mantenendo il controllo statico.
  * Sintassi. Ometti : Tipo quando il compilatore dispone di informazioni
  * sufficienti.
  */
object TypeInference {
  // Esempio fondamentale. Ometti : Tipo quando il compilatore dispone di informazioni sufficienti.
  val count = 42 // Tipo inferito Int.

  // Esempi aggiuntivi. Ridurre le annotazioni ripetitive mantenendo il controllo statico.
  val lengths: List[Int] = {
    List("ab", "c").map(word => word.length) // word è una String.
  }

  // Semantica. Il tipo atteso di map guida l'inferenza del parametro della lambda.
  // Confronto con Java. var in Java è limitato alle dichiarazioni locali, mentre Scala inferisce anche tipi di membri.
  // Errori comuni. val size = x => x.length manca di un tipo atteso per x.
  // Best practice. Annota le firme pubbliche quando il tipo inferito potrebbe variare con l'implementazione.
  // Esercizi
  // 1. Rimuovi l'annotazione di lengths e ricostruisci il tipo.
  // 2. Assegna la lambda a un valore di tipo String => Int.
}
