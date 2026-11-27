package learning.typesystem

/** Definizione. Un tipo dipendente usa il nome di un valore nella firma di un
  * altro elemento. Finalità. Conservare in una firma la relazione tra un valore
  * e il tipo che definisce. Sintassi. Dichiara il parametro stabile e poi
  * riferisciti al suo membro di tipo nel risultato.
  */
object DependentTypes:
  // Esempio fondamentale. Dichiara il parametro stabile e poi riferisciti al suo membro di tipo nel risultato.
  trait Key:
    type Value
    def default: Value
  def fallback(key: Key): key.Value = key.default

  // Esempi aggiuntivi.
  object Count extends Key:
    type Value = Int
    val default = 0
  val count: Int = fallback(Count)

  // Semantica. La firma conserva l'associazione con quella chiave e permette di usare Count.Value come Int.
  // Confronto con Java. Java usa in genere Key<V> e parametri di tipo espliciti.
  // Errori comuni. Un ritorno Any perderebbe l'associazione fra chiave e valore.
  // Best practice. Referenzia il parametro del metodo per evitare cast nel chiamante.
  // Esercizi
  // 1. Aggiungi una chiave String.
  // 2. Scrivi un metodo con secondo argomento dipendente dalla chiave.
