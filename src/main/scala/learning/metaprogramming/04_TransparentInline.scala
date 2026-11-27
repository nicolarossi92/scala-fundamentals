package learning.metaprogramming

/** Definizione. Una definizione transparent inline può esporre il tipo preciso
  * dell'espansione. Finalità. Conservare in uscita un tipo altrimenti nascosto
  * dalla firma generale. Sintassi. Premetti transparent inline a def e usa
  * inline if per selezionare un ramo statico.
  */
object TransparentInline:
  // Esempio fondamentale. Premetti transparent inline a def e usa inline if per selezionare un ramo statico.
  transparent inline def choose(inline flag: Boolean): Any =
    inline if flag then 1 else "uno"
  val number: Int = choose(true)

  // Esempi aggiuntivi.
  val word: String = choose(false)
  val length = choose(false).length

  // Semantica. Il compilatore usa il tipo del ramo espanso al punto di chiamata anche se il tipo dichiarato è Any.
  // Confronto con Java. Un metodo Java con ritorno Object non affina il risultato ispezionandone il corpo.
  // Errori comuni. Un flag dinamico non permette di ridurre inline if.
  // Best practice. Esplicita un ritorno stabile se non vuoi esporre dettagli dell'espansione ai client.
  // Esercizi
  // 1. Aggiungi un ramo di tipo Boolean.
  // 2. Rimuovi transparent e confronta la chiamata.
