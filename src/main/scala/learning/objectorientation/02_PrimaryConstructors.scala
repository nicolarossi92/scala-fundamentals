package learning.objectorientation

/** Definizione. Il costruttore primario coincide con l'inizializzazione della
  * classe. Finalità. Inizializzare ogni istanza a partire dagli argomenti
  * forniti. Sintassi. Dichiara i parametri dopo il nome e le inizializzazioni
  * nel corpo.
  */
object PrimaryConstructors:
  // Esempio fondamentale. Dichiara i parametri dopo il nome e le inizializzazioni nel corpo.
  class Square(val side: Int):
    require(side >= 0)

  // Esempi aggiuntivi.
  class Ticket(raw: String):
    val code = raw.trim
    require(code.nonEmpty)
  val valid = new Ticket(" A ")

  // Semantica. Il corpo viene eseguito quando nasce un'istanza.
  // Confronto con Java. Java scrive parametri e inizializzazione in un membro costruttore esplicito.
  // Errori comuni. Leggere membri sovrascritti durante la costruzione può osservare campi non inizializzati.
  // Best practice. Valida gli argomenti prima di esporre l'istanza e limita gli effetti nel corpo.
  // Esercizi
  // 1. Convalida un secondo parametro.
  // 2. Calcola un campo derivato.
