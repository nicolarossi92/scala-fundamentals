package learning.fundamentals

/** Definizione. Un val fissa il riferimento, una var può ricevere un nuovo
  * valore. Finalità. Distinguere dati stabili da stato aggiornabile. Sintassi.
  * Usa val o var seguiti da nome, tipo facoltativo e inizializzatore.
  */
object ValAndVar {
  // Esempio fondamentale. Usa val o var seguiti da nome, tipo facoltativo e inizializzatore.
  val initial: Int = 10

  // Esempi aggiuntivi. Distinguere dati stabili da stato aggiornabile.
  def increment(): Int = {
    var current = initial
    current += 1 // Riassegnazione locale.
    current
  }

  // Semantica. L'immutabilità del riferimento non rende immutabile l'oggetto referenziato.
  // Confronto con Java. val ricorda final, var una variabile locale ordinaria.
  // Errori comuni. initial = 11 è rifiutato perché initial è un val.
  // Best practice. Usa val per impostazione predefinita e limita lo scope delle var.
  // Esercizi
  // 1. Aggiungi un secondo aggiornamento a current.
  // 2. Prova a mutare gli elementi di un Array associato a un val.
}
