package learning.contextualabstractions

/** Definizione. La risoluzione contestuale cerca un valore compatibile con il
  * tipo richiesto. Finalità. Prevedere quale istanza sarà scelta in presenza di
  * default e override locali. Sintassi. Osserva given locali e istanze nei
  * companion associati al tipo richiesto.
  */
object ContextualResolution:
  // Esempio fondamentale. Osserva given locali e istanze nei companion associati al tipo richiesto.
  trait Show[A]:
    def text(value: A): String
  object Show:
    given Show[Int] with
      def text(value: Int): String = value.toString

  // Esempi aggiuntivi.
  def contextDefault: Show[Int] = summon[Show[Int]]
  def localOverride: Show[Int] =
    given Show[Int] with
      def text(value: Int): String = s"numero $value"
    summon[Show[Int]]

  // Semantica. La ricerca sceglie a compilazione tra candidati ammissibili e segnala assenza o ambiguità. given e using rendono espliciti i ruoli degli implicit di Scala 2.
  // Confronto con Java. Java seleziona overload sugli argomenti forniti, senza cercare istanze mancanti nei companion.
  // Errori comuni. Due given locali egualmente specifiche possono causare ambiguità.
  // Best practice. Preferisci companion per un'istanza canonica e mantieni circoscritte quelle alternative.
  // Esercizi
  // 1. Costruisci un caso ambiguo.
  // 2. Risolvi l'ambiguità passando l'istanza esplicitamente.
