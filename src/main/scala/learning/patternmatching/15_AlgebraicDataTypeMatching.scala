package learning.patternmatching

/** Definizione. Il match decompone le alternative e i dati di un tipo
  * algebrico. Finalità. Interpretare ogni costruttore conservandone i tipi dei
  * dati. Sintassi. Dichiara casi e usa un ramo specifico per ciascuno.
  */
object AlgebraicDataTypeMatching:
  // Esempio fondamentale. Dichiara casi e usa un ramo specifico per ciascuno.
  enum Expr:
    case Number(value: Int)
    case Add(left: Expr, right: Expr)

  // Esempi aggiuntivi.
  def evaluate(expr: Expr): Int = expr match
    case Expr.Number(value)    => value
    case Expr.Add(left, right) => evaluate(left) + evaluate(right)
  val total = evaluate(Expr.Add(Expr.Number(2), Expr.Number(3)))

  // Semantica. La selezione riconosce il costruttore e rende disponibili i suoi dati.
  // Confronto con Java. Java può combinare sealed interface e record patterns.
  // Errori comuni. Usare il jolly può nascondere nuove alternative introdotte nel modello.
  // Best practice. Segui la struttura ricorsiva del modello e aggiungi un caso per ogni alternativa.
  // Esercizi
  // 1. Aggiungi una moltiplicazione.
  // 2. Conta i nodi dell'espressione.
