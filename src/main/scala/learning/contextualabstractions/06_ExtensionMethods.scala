package learning.contextualabstractions

/** Definizione. Un'extension aggiunge sintassi di metodo a un tipo esistente.
  * Finalità. Aggiungere sintassi locale a un tipo che non puoi o non vuoi
  * modificare. Sintassi. Scrivi extension (ricevitore: Tipo) e dichiara i def
  * nel blocco.
  */
object ExtensionMethods:
  // Esempio fondamentale. Scrivi extension (ricevitore: Tipo) e dichiara i def nel blocco.
  extension (text: String) def trimmedLength: Int = text.trim.length

  // Esempi aggiuntivi.
  extension [A](items: List[A]) def second: Option[A] = items.drop(1).headOption
  val length = " Ada ".trimmedLength
  val item = List(1, 2).second

  // Semantica. Il compilatore risolve una funzione di estensione disponibile; il tipo JVM del ricevitore non viene modificato.
  // Confronto con Java. Java usa spesso metodi statici di utilità.
  // Errori comuni. Un'estensione fuori scope può richiedere un import.
  // Best practice. Evita nomi che imitano membri esistenti con comportamento inatteso.
  // Esercizi
  // 1. Aggiungi una seconda estensione String.
  // 2. Fai restituire i primi due elementi.
