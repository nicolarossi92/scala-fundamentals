package learning.scalasyntax

/** Definizione. Un alias di import permette di usare un nome locale diverso da
  * quello originale. Finalità. Distinguere nomi uguali o rendere esplicito il
  * ruolo di un import. Sintassi. Usa import percorso.{Vecchio as Nuovo}.
  */
object ImportRenaming:
  // Esempio fondamentale. Usa import percorso.{Vecchio as Nuovo}.
  import scala.collection.mutable.{Map as MutableMap}
  val counts = MutableMap("a" -> 1)

  // Esempi aggiuntivi.
  def compare(): (Int, Int) =
    import scala.collection.immutable.{Map as ImmutableMap}
    val fixed = ImmutableMap("a" -> 2)
    (counts("a"), fixed("a"))

  // Semantica. La rinomina vale nello scope e non cambia il nome originale o il tipo incluso.
  // Confronto con Java. Java usa nomi qualificati in caso di conflitto e non ha import alias.
  // Errori comuni. Il nuovo nome non è disponibile fuori dallo scope dell'import.
  // Best practice. Scegli un nome che chiarisce la provenienza o il significato del membro.
  // Esercizi
  // 1. Aggiungi un alias per ArrayBuffer.
  // 2. Usa l'alias solo in un metodo.
