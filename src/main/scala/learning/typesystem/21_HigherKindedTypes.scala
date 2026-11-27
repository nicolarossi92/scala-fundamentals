package learning.typesystem

/** Definizione. Un parametro higher-kinded varia un costruttore di tipo.
  * Finalità. Definire la stessa operazione per diversi contenitori o contesti.
  * Sintassi. Usa F[_] nella lista dei parametri e F[A] nei tipi applicati.
  */
object HigherKindedTypes:
  // Esempio fondamentale. Usa F[_] nella lista dei parametri e F[A] nei tipi applicati.
  trait Lift[F[_]]:
    def pure[A](value: A): F[A]

  // Esempi aggiuntivi.
  val optionLift: Lift[Option] = new Lift[Option] {
    def pure[A](value: A): Option[A] = Some(value)
  }
  val lifted: Option[Int] = optionLift.pure(3)

  // Semantica. Il compilatore garantisce che il costruttore accetti un tipo e che la relazione A/F[A] sia rispettata.
  // Confronto con Java. Java non parametrizza direttamente un costruttore come List senza il suo argomento.
  // Errori comuni. Lift[Int] viola la forma richiesta.
  // Best practice. Mantieni la firma limitata alle operazioni che l'astrazione deve garantire.
  // Esercizi
  // 1. Implementa Lift[List].
  // 2. Scrivi un metodo generico in F.
