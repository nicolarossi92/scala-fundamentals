package learning.scalasyntax

/** Definizione. L'indentazione significativa delimita alcuni blocchi Scala 3.
  * Finalità. Rendere visibile la struttura dei blocchi attraverso
  * l'allineamento. Sintassi. Indentando dopo =, then, do o : introduci la
  * regione del costrutto.
  */
object SignificantIndentation:
  // Esempio fondamentale. Indentando dopo =, then, do o : introduci la regione del costrutto.
  def fee(member: Boolean): Int =
    if member then 0
    else 5

  // Esempi aggiuntivi.
  def adjusted(price: Int): Int =
    val base = price + 2
    val tax = base / 5
    base + tax

  // Semantica. Il parser riconosce l'apertura e la fine di regioni indentate nei punti ammessi.
  // Confronto con Java. Java richiede le graffe per raggruppare molte istruzioni.
  // Errori comuni. Una riga dedentata troppo presto può spostare un'espressione fuori dal metodo.
  // Best practice. Usa una larghezza costante per l'indentazione ed evita il mescolamento di tab e spazi.
  // Esercizi
  // 1. Riscrivi fee con graffe.
  // 2. Aggiungi un if annidato.
