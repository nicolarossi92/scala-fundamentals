package learning.scalasyntax

/** Definizione. Un operatore infisso che termina con due punti associa a
  * destra. Finalità. Leggere correttamente le catene di operatori come ::.
  * Sintassi. Confronta a :: b con b.::(a).
  */
object RightAssociativeOperators:
  // Esempio fondamentale. Confronta a :: b con b.::(a).
  val values = 1 :: 2 :: Nil

  // Esempi aggiuntivi.
  val dotted = Nil.::(2).::(1)
  val equivalent = values == dotted

  // Semantica. La forma infissa seleziona il ricevitore destro, con regole che preservano l'ordine di valutazione delle espressioni per valore.
  // Confronto con Java. Java non consente di definire operatori associativi propri.
  // Errori comuni. Leggere 1 :: xs come chiamata sul numero individua il ricevitore sbagliato.
  // Best practice. Usa la forma punteggiata per chiarire qual è il ricevitore quando introduci un operatore nuovo.
  // Esercizi
  // 1. Aggiungi un terzo elemento.
  // 2. Riscrivi un'espressione con cons usando il punto.
