package learning.typesystem

/** Definizione. La covarianza conserva la direzione del sottotipo nei tipi
  * parametrizzati. Finalità. Permettere il riuso di produttori specializzati in
  * contesti più generali. Sintassi. Dichiara +A quando A compare in posizioni
  * compatibili con la produzione.
  */
object Covariance:
  // Esempio fondamentale. Dichiara +A quando A compare in posizioni compatibili con la produzione.
  case class Box[+A](value: A)
  val text: Box[Any] = Box("A")

  // Esempi aggiuntivi.
  sealed trait Pet
  case object Cat extends Pet
  def read(box: Box[Pet]): Pet = box.value
  val observed = read(Box(Cat))

  // Semantica. Il compilatore respinge un parametro A in posizione contravariante per prevenire inserimenti incompatibili.
  // Confronto con Java. Java esprime la flessibilità d'uso con ? extends.
  // Errori comuni. Un var di tipo A non è valido in Box[+A].
  // Best practice. Dichiara covarianza quando l'interfaccia espone A in posizioni compatibili.
  // Esercizi
  // 1. Prova un metodo che restituisce A.
  // 2. Aggiungi un altro Pet.
