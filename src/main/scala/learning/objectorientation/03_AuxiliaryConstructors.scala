package learning.objectorientation

/** Definizione. Un costruttore ausiliario fornisce un percorso di
  * inizializzazione alternativo. Finalità. Offrire inizializzazioni alternative
  * mantenendo una base comune. Sintassi. Dichiara def this e inizia con una
  * chiamata a un altro costruttore della classe.
  */
object AuxiliaryConstructors:
  // Esempio fondamentale. Dichiara def this e inizia con una chiamata a un altro costruttore della classe.
  class Size(val width: Int, val height: Int):
    def this(side: Int) = this(side, side)

  // Esempi aggiuntivi.
  val square = new Size(3)
  val rectangle = new Size(2, 4)

  // Semantica. La catena raggiunge sempre il costruttore primario.
  // Confronto con Java. In Java i costruttori sovraccarichi usano il nome della classe.
  // Errori comuni. La chiamata delegata deve essere la prima istruzione in Scala.
  // Best practice. Preferisci una factory nominata se due modalità hanno lo stesso tipo di argomento.
  // Esercizi
  // 1. Aggiungi una forma senza parametri.
  // 2. Confronta con una factory nominata.
