package learning.objectorientation

/** Definizione. Un trait può richiedere argomenti di inizializzazione.
  * Finalità. Rendere espliciti i dati necessari a inizializzare un
  * comportamento condiviso. Sintassi. Dichiara i parametri nella testata e
  * passali in extends.
  */
object TraitParameters:
  // Esempio fondamentale. Dichiara i parametri nella testata e passali in extends.
  trait Label(val prefix: String)

  // Esempi aggiuntivi.
  trait Caption extends Label:
    def text(value: String): String = s"${this.prefix}: $value"
  class Warning extends Label("WARN") with Caption

  // Semantica. Gli argomenti inizializzano il trait tramite la classe che introduce il trait parametrizzato nella gerarchia.
  // Confronto con Java. Le interfacce Java non hanno costruttori con parametri.
  // Errori comuni. Un trait genitore parametrizzato deve ricevere gli argomenti nel punto appropriato della gerarchia.
  // Best practice. Evita nel costruttore del trait l'accesso a membri che una sottoclasse deve ancora inizializzare.
  // Esercizi
  // 1. Aggiungi due prefissi diversi.
  // 2. Propaga un parametro dal costruttore di Warning.
