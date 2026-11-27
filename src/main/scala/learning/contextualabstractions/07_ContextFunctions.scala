package learning.contextualabstractions

/** Definizione. Una funzione contestuale rappresenta un calcolo che richiede un
  * contesto quando è applicato. Finalità. Posticipare la richiesta del contesto
  * fino all'applicazione del calcolo. Sintassi. Scrivi A ?=> B per la firma e
  * (x: A) ?=> corpo per il letterale.
  */
object ContextFunctions:
  // Esempio fondamentale. Scrivi A ?=> B per la firma e (x: A) ?=> corpo per il letterale.
  case class Settings(prefix: String)
  val prefix: Settings ?=> String = (settings: Settings) ?=> settings.prefix

  // Esempi aggiuntivi.
  def render(name: String): Settings ?=> String = s"$prefix $name"
  def preview(name: String): String =
    given Settings = Settings("Ciao")
    render(name)

  // Semantica. In un contesto che richiede B, l'applicazione può inserire automaticamente la given A.
  // Confronto con Java. Java rappresenterebbe la dipendenza come Function<Settings, String> esplicita.
  // Errori comuni. Valutare la funzione senza Settings disponibile causa un errore di risoluzione.
  // Best practice. Usa ?=> quando il calcolo deve essere trasferito come valore, e using per il semplice passaggio di dipendenze.
  // Esercizi
  // 1. Aggiungi un campo Settings.
  // 2. Usa la stessa funzione con due contesti.
