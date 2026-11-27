package learning.metaprogramming

/** Definizione. Un inline match deve essere risolto al momento dell'espansione.
  * Finalità. Eliminare rami del codice che il compilatore può risolvere
  * staticamente. Sintassi. Usa inline davanti al selettore seguito da match.
  */
object InlineMatch:
  // Esempio fondamentale. Usa inline davanti al selettore seguito da match.
  inline def label(inline n: Int): String = inline n match
    case 0 => "zero"
    case _ => "altro"
  val zero = label(0)

  // Esempi aggiuntivi.
  val one = label(1)
  val two = label(2)

  // Semantica. Il compilatore lascia nel codice il ramo selezionato; un selettore non riducibile può produrre un errore di compilazione.
  // Confronto con Java. Lo switch ordinario Java seleziona a runtime.
  // Errori comuni. Chiamare label con una lettura dinamica non offre un selettore riducibile a compilazione.
  // Best practice. Dichiara il requisito statico nella firma o offri un metodo ordinario per dati dinamici.
  // Esercizi
  // 1. Aggiungi un caso per uno.
  // 2. Confronta con un match senza inline.
