package learning.errorhandling

/** Definizione. Option rappresenta presenza o assenza nel tipo. Finalità.
  * Rendere evidente che una ricerca o conversione può non produrre dati.
  * Sintassi. Usa Option(value), map e getOrElse.
  */
object OptionExamples:
  // Esempio fondamentale. Usa Option(value), map e getOrElse.
  val name: Option[String] = Option("Ada")

  // Esempi aggiuntivi.
  def clean(raw: String): String =
    Option(raw).map(_.trim).filter(_.nonEmpty).getOrElse("anonimo")

  // Semantica. Option(null) produce None e map viene saltato su None.
  // Confronto con Java. Optional Java svolge un ruolo simile.
  // Errori comuni. get su None lancia e un Option non conserva il motivo dell'assenza.
  // Best practice. Usa Either quando il chiamante deve distinguere i motivi dell'assenza.
  // Esercizi
  // 1. Prova con null e con spazi.
  // 2. Concatena una ricerca opzionale con flatMap.
