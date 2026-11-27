package learning.collections

/** Definizione. Un Set contiene elementi unici secondo la sua regola di
  * equivalenza. Finalità. Eseguire test di appartenenza e operazioni
  * insiemistiche. Sintassi. Usa contains, +, intersect e diff.
  */
object SetExamples:
  // Esempio fondamentale. Usa contains, +, intersect e diff.
  val colors = Set("rosso", "blu", "rosso")
  val containsBlue = colors.contains("blu")

  // Esempi aggiuntivi.
  val visible = colors.intersect(Set("blu", "verde"))
  val missing = colors.diff(visible)

  // Semantica. Un Set standard basato su hash usa uguaglianza e hash coerenti.
  // Confronto con Java. HashSet Java è un equivalente mutabile comune.
  // Errori comuni. L'ordine di iterazione di Set non va assunto senza una rappresentazione ordinata.
  // Best practice. Scegli esplicitamente un insieme ordinato se l'ordine fa parte del contratto.
  // Esercizi
  // 1. Unisci due insiemi.
  // 2. Rimuovi un colore.
