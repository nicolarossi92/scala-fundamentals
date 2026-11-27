package learning.objectorientation

/** Definizione. I modificatori di accesso limitano chi può usare un membro.
  * Finalità. Proteggere lo stato e definire la superficie dell'API. Sintassi.
  * Usa private, protected o un qualificatore come private[objectorientation].
  */
object AccessModifiers:
  // Esempio fondamentale. Usa private, protected o un qualificatore come private[objectorientation].
  class Locker(private val code: String):
    def opens(candidate: String): Boolean = candidate == code

  // Esempi aggiuntivi.
  class Base:
    protected def label: String = "base"
  class Child extends Base:
    def read: String = label

  // Semantica. Il compilatore verifica l'accesso dal punto d'uso.
  // Confronto con Java. protected in Java dà accesso anche dallo stesso package, diversamente dalla forma Scala non qualificata.
  // Errori comuni. locker.code è rifiutato da un chiamante esterno.
  // Best practice. Usa lo scope più ristretto che consente ai chiamanti richiesti di accedere al membro.
  // Esercizi
  // 1. Aggiungi un membro visibile al package.
  // 2. Prova l'accesso protetto da una classe estranea.
