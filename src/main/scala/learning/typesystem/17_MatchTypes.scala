package learning.typesystem

/** Definizione. Un match type seleziona un tipo risultante secondo la forma del
  * tipo in ingresso. Finalità. Esprimere un risultato di tipo che varia con la
  * forma dell'ingresso. Sintassi. Dichiara type F[X] = X match seguito da casi
  * di tipo.
  */
object MatchTypes:
  // Esempio fondamentale. Dichiara type F[X] = X match seguito da casi di tipo.
  type Element[X] = X match
    case List[t] => t
    case String  => Char

  // Esempi aggiuntivi.
  val number: Element[List[Int]] = 7
  val letter: Element[String] = 'A'

  // Semantica. La riduzione è statica e può restare sospesa se il tipo astratto non determina un caso; il compilatore rifiuta valori incompatibili con il risultato ridotto.
  // Confronto con Java. Java non permette un match generale fra tipi negli alias.
  // Errori comuni. Una forma senza caso applicabile non produce automaticamente un tipo di ripiego.
  // Best practice. Documenta i casi riducibili e aggiungi un fallback solo se significativo.
  // Esercizi
  // 1. Aggiungi Vector al match.
  // 2. Prova il risultato con List[Boolean].
