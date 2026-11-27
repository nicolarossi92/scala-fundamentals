package learning.scalasyntax

/** Definizione. L'import wildcard rende disponibili molti membri ordinari di
  * uno scope. Finalità. Accedere a un gruppo coerente di definizioni senza
  * elencarle singolarmente. Sintassi. Scrivi import percorso.* e usa un import
  * given separato per le istanze contestuali.
  */
object WildcardImports:
  // Esempio fondamentale. Scrivi import percorso.* e usa un import given separato per le istanze contestuali.
  object Numbers:
    val first = 1
    val second = 2
  def sum: Int =
    import Numbers.*
    first + second

  // Esempi aggiuntivi.
  object Labels:
    val left = "L"
    val right = "R"
  def joined: String =
    import Labels.*
    left + right

  // Semantica. Il compilatore risolve i nomi importati lessicalmente, con regole distinte per le given.
  // Confronto con Java. Java usa * per package e import statici con wildcard per membri statici.
  // Errori comuni. Wildcard da sorgenti diversi possono rendere un nome ambiguo.
  // Best practice. Limita il wildcard a uno scope ristretto se una futura aggiunta può introdurre ambiguità.
  // Esercizi
  // 1. Usa import mirati per sum.
  // 2. Crea uno scope con due import che espongono first.
