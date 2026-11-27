package learning.typesystem

/** Definizione. Un metodo generico accetta tipi scelti a ogni chiamata.
  * Finalità. Riutilizzare un algoritmo preservando la relazione tra input e
  * output. Sintassi. Metti [A] dopo il nome e usa A negli argomenti e nel
  * risultato.
  */
object GenericMethods:
  // Esempio fondamentale. Metti [A] dopo il nome e usa A negli argomenti e nel risultato.
  def identity[A](value: A): A = value
  val number = identity(7)

  // Esempi aggiuntivi.
  def pair[A, B](a: A, b: B): (A, B) = (a, b)
  val result = pair[String, Int]("A", 3)

  // Semantica. Il compilatore controlla la coerenza fra tipo scelto, parametri e risultato.
  // Confronto con Java. Java dichiara i parametri del metodo prima del tipo di ritorno.
  // Errori comuni. identity[Int]("A") viola l'argomento scelto.
  // Best practice. Dichiara solo i parametri di tipo che esprimono una relazione necessaria.
  // Esercizi
  // 1. Implementa una scelta tra due A.
  // 2. Prova una chiamata completamente inferita.
