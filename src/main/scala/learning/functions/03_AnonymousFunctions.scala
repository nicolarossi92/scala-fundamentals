package learning.functions

/** Definizione. Una lambda definisce una funzione senza dichiarare un metodo.
  * Finalità. Scrivere la trasformazione vicino al punto d'uso. Sintassi. Scrivi
  * (x: Tipo) => corpo o lascia inferire il tipo di x.
  */
object AnonymousFunctions {
  // Esempio fondamentale. Scrivi (x: Tipo) => corpo o lascia inferire il tipo di x.
  val next = (n: Int) => n + 1

  // Esempi aggiuntivi. Scrivere la trasformazione vicino al punto d'uso.
  val products = List(2, 3).map(n => n * next(n))

  // Semantica. map fornisce il tipo atteso per il parametro n.
  // Confronto con Java. Le lambda Java usano ->.
  // Errori comuni. Una lambda senza contesto può richiedere tipi espliciti.
  // Best practice. Estrai un metodo se la lambda è lunga o va condivisa.
  // Esercizi
  // 1. Scrivi una lambda binaria.
  // 2. Annota il parametro passato a map.
}
