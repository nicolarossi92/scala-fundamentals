package learning.fundamentals

/** Definizione. Un blocco raggruppa definizioni ed espressioni con scope
  * locale. Finalità. Calcolare un valore mediante passaggi intermedi. Sintassi.
  * Usa le graffe o l'indentazione dove la grammatica la consente.
  */
object CodeBlocks {
  // Esempio fondamentale. Usa le graffe o l'indentazione dove la grammatica la consente.
  val total = {
    val base = 10
    base + 2 // Ultima espressione.
  }

  // Esempi aggiuntivi. Calcolare un valore mediante passaggi intermedi.
  def adjusted(price: Int): Int =
    val tax = price / 5
    price + tax

  // Semantica. Il risultato coincide con l'ultima espressione del blocco.
  // Confronto con Java. Un blocco ordinario Java non produce direttamente un valore, mentre un ramo di switch può usare yield.
  // Errori comuni. base non è accessibile fuori dalle graffe in cui è definito.
  // Best practice. Usa i blocchi per mantenere locali i nomi intermedi.
  // Esercizi
  // 1. Calcola il perimetro con due definizioni locali.
  // 2. Riscrivi total usando l'indentazione.
}
