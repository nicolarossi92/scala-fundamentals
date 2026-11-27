package learning.scalasyntax

/** Definizione. Un end marker chiarisce dove termina una regione indentata.
  * Finalità. Rendere rintracciabile la fine di definizioni lunghe o annidate.
  * Sintassi. Scrivi end seguito dal nome della definizione o dalla parola
  * chiave consentita, al livello dell'apertura.
  */
object EndMarkers:
  // Esempio fondamentale. Scrivi end seguito dal nome della definizione o dalla parola chiave consentita, al livello dell'apertura.
  def label(n: Int): String =
    if n > 0 then "positivo" else "altro"
  end label

  // Esempi aggiuntivi.
  object Nested:
    def square(n: Int): Int =
      n * n
    end square
  end Nested

  // Semantica. Il marker è verificato dal parser e non esegue codice.
  // Confronto con Java. Una graffa di chiusura Java non è accompagnata dal nome della regione.
  // Errori comuni. end con nome o livello errato causa diagnostici di sintassi.
  // Best practice. Usa i marker dove chiudono un blocco distante dalla testata.
  // Esercizi
  // 1. Aggiungi un marker a una classe lunga.
  // 2. Rimuovi end label e confronta il risultato.
