package learning.metaprogramming

/** Definizione. Uno splice inserisce un frammento di codice tipizzato in una
  * quote. Finalità. Riunire espressioni generate separatamente in
  * un'espressione più grande. Sintassi. Dentro una quote usa ${espressione}
  * dove l'espressione produce Expr del tipo richiesto.
  */
object Splices:
  // Esempio fondamentale. Dentro una quote usa ${espressione} dove l'espressione produce Expr del tipo richiesto.
  import scala.quoted.{Expr, Quotes}
  def increment(value: Expr[Int])(using Quotes): Expr[Int] = '{ ${ value } + 1 }

  // Esempi aggiuntivi.
  def add(left: Expr[Int], right: Expr[Int])(using Quotes): Expr[Int] =
    '{ ${ left } + ${ right } }

  // Semantica. Lo splice combina gli alberi durante la costruzione, l'addizione generata avviene al runtime salvo ottimizzazioni.
  // Confronto con Java. Java non dispone di quote e splice tipizzati nel sorgente standard.
  // Errori comuni. Inserire Expr[String] in una posizione che richiede Int viene rifiutato.
  // Best practice. Usa lo splice una volta se il frammento inserito potrebbe produrre effetti.
  // Esercizi
  // 1. Crea uno splice dentro una chiamata a math.abs.
  // 2. Combina due quote String.
