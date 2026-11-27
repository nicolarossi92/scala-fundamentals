package learning.metaprogramming

/** Definizione. Una quote rappresenta codice tipizzato come valore della macro.
  * Finalità. Costruire codice con tipi controllati dal compilatore. Sintassi.
  * Usa '{ espressione } in un metodo con using Quotes, e Expr[A] come
  * risultato.
  */
object Quotes:
  // Esempio fondamentale. Usa '{ espressione } in un metodo con using Quotes, e Expr[A] come risultato.
  import scala.quoted.{Expr, Quotes}
  def constant(using Quotes): Expr[Int] = '{ 42 }

  // Esempi aggiuntivi.
  def greeting(using Quotes): Expr[String] =
    '{ "Ciao".toUpperCase(java.util.Locale.ROOT) }

  // Semantica. Costruire la quote prepara il codice. La chiamata a toUpperCase fa parte del codice generato, non del corpo eseguito dalla macro.
  // Confronto con Java. Java può costruire AST tramite strumenti esterni al linguaggio.
  // Errori comuni. Leggere una variabile locale ordinaria dal livello sbagliato può violare la disciplina degli stadi.
  // Best practice. Usa Expr[T] con il tipo più preciso garantito dal frammento.
  // Esercizi
  // 1. Quota un Boolean.
  // 2. Quota la costruzione di una coppia.
