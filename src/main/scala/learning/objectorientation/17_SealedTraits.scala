package learning.objectorientation

/** Definizione. Un sealed trait chiude la famiglia dei sottotipi diretti nel
  * file. Finalità. Tenere insieme i casi di un modello finito. Sintassi.
  * Dichiara sealed trait e i suoi casi nello stesso sorgente.
  */
object SealedTraits:
  // Esempio fondamentale. Dichiara sealed trait e i suoi casi nello stesso sorgente.
  sealed trait Signal
  case object Stop extends Signal
  case object Go extends Signal

  // Esempi aggiuntivi.
  def allows(signal: Signal): Boolean = signal match
    case Stop => false
    case Go   => true

  // Semantica. I casi diretti noti permettono l'analisi di copertura del match.
  // Confronto con Java. Java offre interfacce sealed con sottotipi autorizzati.
  // Errori comuni. Un sottotipo diretto lasciato aperto può avere ulteriori discendenti.
  // Best practice. Elenca i casi nei match che devono essere rivalutati quando il modello cresce.
  // Esercizi
  // 1. Aggiungi Slow.
  // 2. Sostituisci i singleton con casi con dati.
