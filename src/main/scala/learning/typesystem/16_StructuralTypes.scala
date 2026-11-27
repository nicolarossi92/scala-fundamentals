package learning.typesystem

/** Definizione. Un tipo strutturale richiede una forma di membri anziché un
  * nome nominale. Finalità. Accettare oggetti compatibili per forma senza
  * introdurre un supertipo comune. Sintassi. Definisci un raffinamento con i
  * membri richiesti e scegli il meccanismo Selectable.
  */
object StructuralTypes:
  // Esempio fondamentale. Definisci un raffinamento con i membri richiesti e scegli il meccanismo Selectable.
  import scala.reflect.Selectable.reflectiveSelectable
  type Named = { def name: String }
  def read(value: Named): String = value.name

  // Esempi aggiuntivi.
  class User(val name: String)
  val shown = read(new User("Ada"))

  // Semantica. Il compilatore verifica i membri richiesti dove il valore viene assegnato; reflectiveSelectable effettua l'accesso con riflessione sulla JVM.
  // Confronto con Java. Java usa interfacce nominali o riflessione esplicita.
  // Errori comuni. Omettere reflectiveSelectable qui impedisce la selezione strutturale.
  // Best practice. Preferisci un trait nominale quando controlli le classi e vuoi evitare la riflessione.
  // Esercizi
  // 1. Aggiungi un membro age.
  // 2. Confronta la firma con un trait nominale.
