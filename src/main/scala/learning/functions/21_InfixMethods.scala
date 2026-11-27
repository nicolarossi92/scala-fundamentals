package learning.functions

/** Definizione. Un metodo infix può comparire fra ricevitore e argomento.
  * Finalità. Rendere leggibili alcune operazioni binarie del dominio. Sintassi.
  * Dichiara infix def e usa ricevitore metodo argomento.
  */
object InfixMethods {
  // Esempio fondamentale. Dichiara infix def e usa ricevitore metodo argomento.
  final case class Point(x: Int) {
    infix def movedBy(delta: Int): Point = Point(x + delta)
  }
  val moved = Point(2) movedBy 3

  // Esempi aggiuntivi. Rendere leggibili alcune operazioni binarie del dominio.
  val chained = (Point(2) movedBy 3) movedBy 4
  val dotted = Point(2).movedBy(3).movedBy(4)

  // Semantica. La forma infissa usa la stessa risoluzione della chiamata con punto.
  // Confronto con Java. Java riserva la forma infissa agli operatori previsti dalla grammatica.
  // Errori comuni. Omettere parentesi in espressioni miste può cambiare il raggruppamento.
  // Best practice. Riserva la forma infissa a nomi chiari anche senza il punto.
  // Esercizi
  // 1. Aggiungi un confronto infisso.
  // 2. Riscrivi una catena usando chiamate con il punto.
}
