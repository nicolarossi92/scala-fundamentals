package learning.functionalprogramming

/** Definizione. Un tipo somma rappresenta una scelta fra alternative
  * distinguibili. Finalità. Esplicitare un insieme chiuso di scelte mutuamente
  * esclusive. Sintassi. Dichiara enum e modella ciascuna alternativa come case.
  */
object SumTypes:
  // Esempio fondamentale. Dichiara enum e modella ciascuna alternativa come case.
  enum Access:
    case Guest, Member

  // Esempi aggiuntivi.
  enum Search:
    case Found(index: Int)
    case Missing
  def index(result: Search): Option[Int] = result match
    case Search.Found(n) => Some(n)
    case Search.Missing  => None

  // Semantica. Ogni valore appartiene a un caso e la copertura dei casi può essere controllata.
  // Confronto con Java. Java può usare enum per alternative senza dati e tipi sealed per dati differenti.
  // Errori comuni. Una stringa libera non impedisce alternative sconosciute.
  // Best practice. Elenca i casi quando vuoi che un'estensione del modello faccia emergere i punti da aggiornare.
  // Esercizi
  // 1. Aggiungi Admin.
  // 2. Modella una ricerca che può anche fallire.
