package learning.typesystem

/** Definizione. Un'unione accetta valori appartenenti a uno dei tipi indicati.
  * Finalità. Accettare alternative provenienti da tipi esistenti senza
  * avvolgerle in un nuovo tipo. Sintassi. Scrivi A | B e restringi il valore
  * con match.
  */
object UnionTypes:
  // Esempio fondamentale. Scrivi A | B e restringi il valore con match.
  def text(value: Int | String): String = value match
    case n: Int    => n.toString
    case s: String => s

  // Esempi aggiuntivi.
  val input: Int | String = 3
  val displayed = text(input)

  // Semantica. Il compilatore respinge Boolean e può verificare la copertura dei due rami.
  // Confronto con Java. Java ha alcune forme speciali di unione, come multi-catch, senza un tipo unione generale per parametri.
  // Errori comuni. Chiamare length sull'unione è invalido prima di restringere il valore a String.
  // Best practice. Preferisci un enum quando ogni alternativa appartiene a un dominio con nomi e dati propri.
  // Esercizi
  // 1. Aggiungi Boolean all'unione.
  // 2. Accetta due tipi di identificativo.
