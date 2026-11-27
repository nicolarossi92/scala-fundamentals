package learning.objectorientation

/** Definizione. Una classe astratta può fornire stato e lasciare membri da
  * implementare. Finalità. Fornire una struttura comune lasciando alcuni metodi
  * alle sottoclassi. Sintassi. Dichiara abstract class e ometti il corpo dei
  * membri astratti.
  */
object AbstractClasses:
  // Esempio fondamentale. Dichiara abstract class e ometti il corpo dei membri astratti.
  abstract class Shape:
    def area: Int

  // Esempi aggiuntivi.
  abstract class NamedShape(val name: String) extends Shape
  class Square(side: Int) extends NamedShape("quadrato"):
    def area: Int = side * side

  // Semantica. L'implementazione viene scelta dinamicamente sull'istanza concreta.
  // Confronto con Java. Java ha classi astratte con lo stesso ruolo di base.
  // Errori comuni. new Shape è rifiutato perché il tipo è astratto.
  // Best practice. Scegli una classe astratta quando vuoi una gerarchia con una base comune esplicita.
  // Esercizi
  // 1. Implementa Rectangle.
  // 2. Aggiungi un metodo concreto.
