package learning.objectorientation

/** Definizione. copy costruisce una variante di una case class riusando i campi
  * omessi. Finalità. Aggiornare un valore composto preservando la versione
  * precedente. Sintassi. Chiama copy con gli argomenti nominati che vuoi
  * sostituire.
  */
object CopyMethod:
  // Esempio fondamentale. Chiama copy con gli argomenti nominati che vuoi sostituire.
  case class Point(x: Int, y: Int)
  val original = Point(1, 2)
  val moved = original.copy(x = 3)

  // Esempi aggiuntivi.
  case class Scene(center: Point, title: String)
  val scene = Scene(original, "A")
  val translated = scene.copy(center = scene.center.copy(y = 9))

  // Semantica. La copia è superficiale, quindi i riferimenti omessi sono condivisi.
  // Confronto con Java. I record Java non generano ordinariamente un copy con default.
  // Errori comuni. Copiare un riferimento mutabile non duplica il suo contenuto.
  // Best practice. Copia anche le componenti annidate che devono cambiare.
  // Esercizi
  // 1. Modifica due coordinate.
  // 2. Cambia il titolo mantenendo il centro.
