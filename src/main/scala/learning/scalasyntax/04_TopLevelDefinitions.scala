package learning.scalasyntax

/** Definizione. Scala permette def, val e tipi direttamente nel package.
  * Finalità. Esporre funzioni e dati del package senza un oggetto contenitore
  * artificiale. Sintassi. Colloca le definizioni allo stesso livello di object,
  * fuori dal suo corpo.
  */
// Esempio fondamentale. Colloca le definizioni allo stesso livello di object, fuori dal suo corpo.
def learnerGreeting(name: String): String = s"Ciao $name"

// Esempi aggiuntivi.
val learnerDefaultName: String = "Ada"
def learnerDefaultGreeting: String = learnerGreeting(learnerDefaultName)

// Semantica. Sul backend JVM il compilatore raggruppa queste definizioni in supporti sintetici.
// Confronto con Java. I normali metodi Java appartengono a una classe, anche quando questa è implicita nel sorgente.
// Errori comuni. Un nome pubblico a livello di package può collidere con un'altra definizione nello stesso package.
// Best practice. Scegli nomi top-level distintivi e mantieni private le definizioni di supporto.
// Esercizi
// 1. Aggiungi un type alias top-level.
// 2. Rendi privata una funzione di supporto.
