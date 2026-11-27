package learning.typesystem

/** Definizione. L'invarianza non propaga relazioni di sottotipo attraverso il
  * costruttore di tipo. Finalità. Consentire lettura e scrittura mantenendo un
  * tipo di elemento coerente. Sintassi. Dichiara [A] senza annotazione di
  * varianza.
  */
object Invariance:
  // Esempio fondamentale. Dichiara [A] senza annotazione di varianza.
  class Cell[A](var value: A)
  val text = new Cell("A")

  // Esempi aggiuntivi.
  def replace[A](cell: Cell[A], value: A): A =
    cell.value = value
    cell.value
  val changed = replace(text, "B")

  // Semantica. Cell[String] non è Cell[Any], così un'altra vista non può inserire un valore incompatibile.
  // Confronto con Java. I generici Java sono invarianti per impostazione predefinita.
  // Errori comuni. Assegnare Cell[String] a Cell[Any] viene rifiutato.
  // Best practice. Mantieni invarianti i tipi mutabili che leggono e scrivono A.
  // Esercizi
  // 1. Prova a scrivere un numero nella cella testuale.
  // 2. Confronta una cella a sola lettura.
