package learning.functionalprogramming

/** Definizione. Una funzione pura restituisce lo stesso risultato per gli
  * stessi input e non produce effetti osservabili. Finalità. Rendere il
  * risultato riproducibile a partire dai soli input. Sintassi. Passa
  * esplicitamente i dati necessari e restituisci nuovi valori.
  */
object PureFunctions:
  // Esempio fondamentale. Passa esplicitamente i dati necessari e restituisci nuovi valori.
  def square(n: Int): Int = n * n

  // Esempi aggiuntivi.
  case class Cart(prices: List[Int])
  def add(cart: Cart, price: Int): Cart =
    cart.copy(prices = price :: cart.prices)

  // Semantica. Il compilatore Scala ordinario non impone la purezza del corpo.
  // Confronto con Java. Anche un metodo Java può essere puro; static da solo non lo garantisce.
  // Errori comuni. Leggere un orologio interno rende il risultato dipendente dall'ambiente.
  // Best practice. Passa tempo, configurazione e altri dati ambientali come parametri.
  // Esercizi
  // 1. Passa l'ora come parametro.
  // 2. Aggiungi un calcolo puro del totale.
