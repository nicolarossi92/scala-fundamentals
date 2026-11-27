package learning.scalasyntax

/** Definizione. Un metodo Scala può avere un nome composto da simboli.
  * Finalità. Esporre operazioni con simboli familiari al dominio. Sintassi.
  * Dichiara def seguito da un identificatore simbolico e dai parametri.
  */
object SymbolicMethodNames:
  // Esempio fondamentale. Dichiara def seguito da un identificatore simbolico e dai parametri.
  case class Distance(meters: Int):
    def +(other: Distance): Distance = Distance(meters + other.meters)

  // Esempi aggiuntivi.
  val total = Distance(2) + Distance(5)
  val same = Distance(2).+(Distance(5))

  // Semantica. Questa operazione usa la normale risoluzione dei metodi in base al tipo del ricevitore.
  // Confronto con Java. Java non consente nomi di metodo come +.
  // Errori comuni. Scegliere un simbolo senza significato noto rende difficile interpretarne precedenza ed effetto.
  // Best practice. Preferisci un nome alfanumerico se il simbolo nasconde la semantica.
  // Esercizi
  // 1. Aggiungi una sottrazione.
  // 2. Definisci un metodo simbolico per la concatenazione di due etichette.
