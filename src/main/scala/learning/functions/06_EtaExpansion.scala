package learning.functions

/** Definizione. L'eta expansion trasforma un riferimento a metodo in un valore
  * funzione. Finalità. Passare un metodo esistente a un'API che accetta
  * funzioni. Sintassi. Usa il nome del metodo senza applicarlo.
  */
object EtaExpansion {
  // Esempio fondamentale. Usa il nome del metodo senza applicarlo.
  def square(n: Int): Int = n * n
  val transform: Int => Int = square

  // Esempi aggiuntivi. Passare un metodo esistente a un'API che accetta funzioni.
  val transforms = List(square) // List[Int => Int].
  val results = List(2, 3).map(square)

  // Semantica. La funzione generata delega al metodo al momento della chiamata.
  // Confronto con Java. Java usa method reference come Owner::square.
  // Errori comuni. square(2) passa un Int dove potrebbe servire una funzione.
  // Best practice. Indica il tipo atteso per disambiguare metodi sovraccarichi.
  // Esercizi
  // 1. Converti un metodo binario.
  // 2. Annota il tipo di transforms.
}
