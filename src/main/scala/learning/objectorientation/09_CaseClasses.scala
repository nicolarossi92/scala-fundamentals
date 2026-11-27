package learning.objectorientation

/** Definizione. Una case class è una classe orientata ai dati con operazioni
  * generate. Finalità. Rappresentare dati con uguaglianza strutturale e
  * destrutturazione. Sintassi. Premetti case a class e dichiara le componenti
  * nel costruttore.
  */
object CaseClasses:
  // Esempio fondamentale. Premetti case a class e dichiara le componenti nel costruttore.
  case class Point(x: Int, y: Int)
  val origin = Point(0, 0)

  // Esempi aggiuntivi.
  val equal = origin == Point(0, 0)
  val Point(x, y) = origin

  // Semantica. Il compilatore genera accessori e comportamento di uguaglianza strutturale per questo esempio.
  // Confronto con Java. Un record Java fornisce funzioni simili.
  // Errori comuni. Un campo mutabile può rendere instabile hashCode.
  // Best practice. Usa componenti immutabili per mantenere stabile l'uguaglianza.
  // Esercizi
  // 1. Aggiungi un campo.
  // 2. Usa Point come chiave.
