package learning.objectorientation

/** Definizione. I parametri del costruttore possono restare interni o diventare
  * proprietà. Finalità. Esporre solo i dati che fanno parte dell'interfaccia
  * pubblica. Sintassi. Aggiungi val per un accessore e var per lettura e
  * scrittura.
  */
object ConstructorParameters:
  // Esempio fondamentale. Aggiungi val per un accessore e var per lettura e scrittura.
  class User(val name: String, secret: String):
    def accepts(candidate: String): Boolean = candidate == secret

  // Esempi aggiuntivi.
  class Session(var active: Boolean)
  def close(session: Session): Unit = session.active = false

  // Semantica. Un parametro senza val o var può essere conservato privatamente se un metodo lo usa.
  // Confronto con Java. Java richiede di dichiarare e valorizzare i campi separatamente.
  // Errori comuni. user.secret è inaccessibile tramite l'interfaccia pubblica.
  // Best practice. Usa val per una proprietà leggibile e mantieni private le credenziali.
  // Esercizi
  // 1. Aggiungi un parametro privato.
  // 2. Sostituisci var con val e osserva il setter.
