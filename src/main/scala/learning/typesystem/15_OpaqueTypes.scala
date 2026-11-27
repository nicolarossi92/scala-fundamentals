package learning.typesystem

/** Definizione. Un tipo opaco nasconde la rappresentazione fuori dallo scope in
  * cui viene definito. Finalità. Distinguere valori di dominio senza introdurre
  * una classe wrapper dedicata. Sintassi. Scrivi opaque type Nome = Tipo e
  * controlla la costruzione nello scope che conosce la rappresentazione.
  */
object OpaqueTypes:
  // Esempio fondamentale. Scrivi opaque type Nome = Tipo e controlla la costruzione nello scope che conosce la rappresentazione.
  object UserId:
    opaque type Value = Long
    def from(raw: Long): Option[Value] = Option.when(raw > 0)(raw)
    extension (id: Value) def asLong: Long = id

  // Esempi aggiuntivi.
  val parsed: Option[UserId.Value] = UserId.from(7)
  val raw = parsed.map(_.asLong)

  // Semantica. Fuori da UserId il compilatore impedisce di usare Long come Value; la rappresentazione non richiede un wrapper dedicato.
  // Confronto con Java. Java usa spesso un record wrapper allocabile.
  // Errori comuni. val id: UserId.Value = 7L è respinto nel client.
  // Best practice. Mantieni piccola l'implementazione che vede la rappresentazione e valida le costruzioni.
  // Esercizi
  // 1. Aggiungi un secondo identificativo opaco.
  // 2. Esegui una conversione pubblica controllata.
