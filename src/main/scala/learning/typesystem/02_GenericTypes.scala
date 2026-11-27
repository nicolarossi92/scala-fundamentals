package learning.typesystem

/** Definizione. Un tipo generico conserva una relazione tra i dati e il loro
  * tipo. Finalità. Conservare il tipo del contenuto senza replicare una classe
  * per ogni tipo concreto. Sintassi. Dichiara class Nome[A] e istanzia con un
  * tipo concreto o inferito.
  */
object GenericTypes:
  // Esempio fondamentale. Dichiara class Nome[A] e istanzia con un tipo concreto o inferito.
  case class Box[A](value: A)
  val first: Box[Int] = Box(3)

  // Esempi aggiuntivi.
  def read[A](box: Box[A]): A = box.value
  val text: String = read(Box("dati"))

  // Semantica. Il compilatore impedisce di leggere una Box[String] come Box[Int].
  // Confronto con Java. Java usa parentesi angolari per lo stesso modello nominale.
  // Errori comuni. Omettere il parametro nella firma Box non descrive un tipo completo.
  // Best practice. Esplicita il parametro nelle firme pubbliche che devono garantire un contenuto preciso.
  // Esercizi
  // 1. Crea una Box[Boolean].
  // 2. Definisci una coppia generica.
