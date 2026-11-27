package learning.fundamentals

/** Definizione. Una tupla raggruppa valori anche eterogenei per posizione.
  * Finalità. Restituire più risultati senza creare un tipo nominale. Sintassi.
  * Scrivi (valore1, valore2) e destruttura con val (nome1, nome2).
  */
object Tuples {
  // Esempio fondamentale. Scrivi (valore1, valore2) e destruttura con val (nome1, nome2).
  val entry: (String, Int) = ("Ada", 2)

  // Esempi aggiuntivi. Restituire più risultati senza creare un tipo nominale.
  val (name, score) = entry
  val extended: (String, Int, Boolean) = (name, score, score > 0)

  // Semantica. Ogni posizione conserva il proprio tipo statico.
  // Confronto con Java. Java usa tipicamente record espliciti o tipi della libreria per le coppie.
  // Errori comuni. entry._3 fallisce perché la coppia ha due elementi.
  // Best practice. Preferisci una case class quando i campi hanno significato stabile nel dominio.
  // Esercizi
  // 1. Restituisci minimo e massimo in una coppia.
  // 2. Destruttura una tripla e usa il secondo elemento.
}
