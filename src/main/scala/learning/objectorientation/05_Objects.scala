package learning.objectorientation

/** Definizione. Un object definisce un singleton con un nome stabile. Finalità.
  * Raggruppare servizi e valori condivisi senza crearne copie. Sintassi.
  * Dichiara object e accedi ai membri con il punto.
  */
object Objects:
  // Esempio fondamentale. Dichiara object e accedi ai membri con il punto.
  object Defaults:
    val port = 8080

  // Esempi aggiuntivi.
  object Formatter:
    def clean(raw: String): String = raw.trim
  val clean = Formatter.clean(" A ")

  // Semantica. Il singleton viene inizializzato al primo uso pertinente.
  // Confronto con Java. Java usa spesso membri static o una costante singleton.
  // Errori comuni. new Defaults è scorretto perché Defaults è un valore.
  // Best practice. Evita stato mutabile condiviso in un object se l'uso può essere concorrente.
  // Esercizi
  // 1. Raggruppa due costanti.
  // 2. Definisci un singleton che implementa un trait.
