package learning.functionalprogramming

/** Definizione. Un invariante di dominio è una condizione preservata dalla
  * costruzione e dalle operazioni pubbliche. Finalità. Preservare i vincoli in
  * ogni operazione disponibile dopo la costruzione. Sintassi. Racchiudi la
  * rappresentazione e reimpiega la validazione nelle operazioni che possono
  * rompere il vincolo.
  */
object ModelingDomainInvariants:
  // Esempio fondamentale. Racchiudi la rappresentazione e reimpiega la validazione nelle operazioni che possono rompere il vincolo.
  object Percentage:
    opaque type Value = Int
    def from(n: Int): Option[Value] = Option.when(n >= 0 && n <= 100)(n)

    // Esempi aggiuntivi.
    extension (value: Value)
      def add(delta: Int): Option[Value] =
        val next = value.toLong + delta
        Option.when(next >= 0 && next <= 100)(next.toInt)
  val increased = Percentage.from(80).flatMap(_.add(10))

  // Semantica. Il tipo opaco impedisce al codice esterno di consegnare un Int arbitrario dove serve una percentuale.
  // Confronto con Java. Java può usare un wrapper immutabile con factory.
  // Errori comuni. Restituire Value direttamente da add richiede comunque di preservare il vincolo.
  // Best practice. Controlla overflow e altri limiti della rappresentazione prima di ricostruire il valore.
  // Esercizi
  // 1. Aggiungi una sottrazione controllata.
  // 2. Verifica come trattare valori al limite.
