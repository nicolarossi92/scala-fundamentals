package learning.fundamentals

/** Definizione. L'interpolazione inserisce valori dentro un letterale di
  * stringa. Finalità. Comporre testo leggibile senza concatenazioni ripetute.
  * Sintassi. Usa s con un riferimento preceduto da dollaro o un'espressione fra
  * graffe, f per il formato.
  */
object StringInterpolation {
  // Esempio fondamentale. Usa s con un riferimento preceduto da dollaro o un'espressione fra graffe, f per il formato.
  val name = "Ada"
  val greeting = s"Ciao $name"

  // Esempi aggiuntivi. Comporre testo leggibile senza concatenazioni ripetute.
  val price = 2.5
  val label = f"Totale: ${price * 2}%.2f"

  // Semantica. f controlla a compilazione la compatibilità tra specificatore e tipo.
  // Confronto con Java. String.format in Java interpreta i formati a runtime.
  // Errori comuni. f con un formato intero associato a una String è rifiutato.
  // Best practice. Usa f quando servono precisione o allineamento espliciti.
  // Esercizi
  // 1. Inserisci il risultato di una moltiplicazione.
  // 2. Formatta un numero con tre decimali.
}
