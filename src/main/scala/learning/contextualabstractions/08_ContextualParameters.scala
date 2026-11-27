package learning.contextualabstractions

/** Definizione. Un parametro contestuale rende una dipendenza disponibile nel
  * corpo e ai suoi chiamati. Finalità. Fornire informazioni ambientali alle
  * operazioni di una catena di chiamate. Sintassi. Dichiara using con un nome
  * per l'uso diretto o con il solo tipo per summon.
  */
object ContextualParameters:
  // Esempio fondamentale. Dichiara using con un nome per l'uso diretto o con il solo tipo per summon.
  case class Locale(code: String)
  def code(using locale: Locale): String = locale.code

  // Esempi aggiuntivi.
  def label(key: String)(using Locale): String = s"$code:$key"
  def italian(key: String): String =
    given Locale = Locale("it")
    label(key)

  // Semantica. Il parametro contestuale può soddisfare richieste annidate senza passaggi espliciti.
  // Confronto con Java. Java richiede in genere di inoltrare il contesto nella firma e nella chiamata.
  // Errori comuni. Dimenticare la dipendenza nella firma impedisce al corpo di risolverla.
  // Best practice. Mantieni il contesto immutabile e usa tipi che ne dichiarano chiaramente il ruolo.
  // Esercizi
  // 1. Scrivi una versione con using esplicito.
  // 2. Aggiungi una seconda dipendenza.
