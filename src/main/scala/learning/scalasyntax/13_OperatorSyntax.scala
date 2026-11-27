package learning.scalasyntax

/** Definizione. Gli operatori simbolici binari possono essere chiamate a
  * metodi. Finalità. Leggere correttamente precedenza e raggruppamento degli
  * operatori Scala. Sintassi. Usa sinistra operatore destra o
  * sinistra.operatore(destra).
  */
object OperatorSyntax:
  // Esempio fondamentale. Usa sinistra operatore destra o sinistra.operatore(destra).
  val simple = 2 + 3
  val dotted = 2.+(3)

  // Esempi aggiuntivi.
  val grouped = 2 + 3 * 4
  val explicit = 2 + (3 * 4)

  // Semantica. La precedenza deriva dal primo carattere del nome operatore; qui * ha precedenza maggiore di +.
  // Confronto con Java. In Java la precedenza è fissata per gli operatori del linguaggio senza overload definiti dall'utente.
  // Errori comuni. Mescolare operatori senza conoscere la precedenza può cambiare il risultato.
  // Best practice. Aggiungi parentesi quando l'ordine non è evidente dal contesto.
  // Esercizi
  // 1. Usa parentesi per ottenere 20 nell'esempio.
  // 2. Riscrivi la moltiplicazione con la chiamata puntata.
