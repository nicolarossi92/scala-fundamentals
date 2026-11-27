package learning.metaprogramming

/** Definizione. Una macro esegue codice durante la compilazione per generare
  * un'espressione tipizzata. Finalità. Generare codice specializzato mantenendo
  * un'interfaccia Scala tipizzata. Sintassi. Definisci un inline def con uno
  * splice esterno che invoca un metodo implementativo su Expr.
  */
object BasicMacros:
  // Esempio fondamentale. Definisci un inline def con uno splice esterno che invoca un metodo implementativo su Expr.
  import scala.quoted.{Expr, Quotes}
  inline def increment(value: Int): Int = ${ incrementImpl('value) }
  def incrementImpl(value: Expr[Int])(using Quotes): Expr[Int] = '{
    ${ value } + 1
  }

  // Esempi aggiuntivi.
  inline def opposite(value: Boolean): Boolean = ${ oppositeImpl('value) }
  def oppositeImpl(value: Expr[Boolean])(using Quotes): Expr[Boolean] = '{
    ! ${ value }
  }

  // Semantica. La macro esegue Impl in compilazione. L'operazione generata si esegue quando il programma valuta il risultato. Scala 3.3 richiede un altro sorgente per le chiamate effettive a queste macro.
  // Confronto con Java. Gli annotation processor Java generano sorgenti o diagnostici, con un modello di integrazione diverso.
  // Errori comuni. Una chiamata a increment nello stesso sorgente della sua implementazione viene rifiutata.
  // Best practice. Preferisci inline e scala.compiletime se bastano e separa sempre i sorgenti di implementazione e chiamata.
  // Esercizi
  // 1. Crea un client in un file separato e invoca opposite.
  // 2. Scrivi una macro che generi un controllo di parità.
