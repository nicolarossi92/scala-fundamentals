package learning.scalasyntax

/** Definizione. @main genera un punto di ingresso JVM a partire da un metodo
  * Scala. Finalità. Creare piccoli programmi eseguibili con argomenti già
  * convertiti in tipi Scala. Sintassi. Annota un def con parametri supportati
  * dalla conversione da riga di comando.
  */
// Esempio fondamentale. Annota un def con parametri supportati dalla conversione da riga di comando.
@main def greetLearner(name: String): Unit =
  println(s"Ciao, $name!")

// Esempi aggiuntivi.
@main def showLearnerTotal(left: Int, right: Int): Unit =
  println(left + right)

// Semantica. Il codice generato converte gli argomenti nel tipo richiesto e invoca il metodo. Un Int non valido viene segnalato prima dell'invocazione.
// Confronto con Java. Java usa comunemente main con String[] ed effettua il parsing nel corpo.
// Errori comuni. Due @main pubblici con lo stesso nome nello stesso package possono generare una collisione.
// Best practice. Preferisci argomenti semplici per le dimostrazioni e delega la logica a metodi ordinari.
// Esercizi
// 1. Esegui greetLearner con un nome.
// 2. Passa un argomento non numerico a showLearnerTotal.
